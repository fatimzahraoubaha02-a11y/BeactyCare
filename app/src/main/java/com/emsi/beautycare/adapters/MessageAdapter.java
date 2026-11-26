/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : MessageAdapter.java
 * Description : Adaptateur RecyclerView qui affiche les messages (bulles de chat, cartes produit cliquables et indicateur de typing)
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.activities.ProductDetailsActivity;
import com.emsi.beautycare.models.Message;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageHolder> {

    private final List<Message> messages;

    public MessageAdapter(List<Message> messages) {
        this.messages = messages;
    }

    @Override
    public int getItemViewType(int position) {
        return messages.get(position).getType();
    }

    @NonNull
    @Override
    public MessageHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout;
        switch (viewType) {
            case Message.TYPE_USER:
                layout = R.layout.item_message_user;
                break;
            case Message.TYPE_PRODUCT:
                layout = R.layout.item_message_product;
                break;
            case Message.TYPE_TYPING:
                layout = R.layout.item_message_typing;
                break;
            case Message.TYPE_BOT:
            default:
                layout = R.layout.item_message_bot;
                break;
        }
        View v = LayoutInflater.from(parent.getContext()).inflate(layout, parent, false);
        return new MessageHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageHolder holder, int position) {
        Message message = messages.get(position);
        if (message.getType() == Message.TYPE_PRODUCT) {
            // Format attendu : "nom|description|prix"
            String[] parts = message.getText().split("\\|");
            if (parts.length == 3) {
                holder.tvName.setText(parts[0]);
                holder.tvDesc.setText(parts[1]);
                holder.tvPrice.setText(holder.itemView.getContext()
                        .getString(R.string.price_dh, Integer.parseInt(parts[2])));
                holder.itemView.setOnClickListener(v -> {
                    Intent i = new Intent(v.getContext(), ProductDetailsActivity.class);
                    i.putExtra("name", parts[0]);
                    i.putExtra("description", parts[1]);
                    i.putExtra("price", Double.parseDouble(parts[2]));
                    v.getContext().startActivity(i);
                });
                holder.btnView.setOnClickListener(v -> {
                    Intent i = new Intent(v.getContext(), ProductDetailsActivity.class);
                    i.putExtra("name", parts[0]);
                    i.putExtra("description", parts[1]);
                    i.putExtra("price", Double.parseDouble(parts[2]));
                    v.getContext().startActivity(i);
                });
            }
        } else if (holder.txtMessage != null) {
            holder.txtMessage.setText(message.getText());
        }
    }

    @Override
    public int getItemCount() { return messages.size(); }

    static class MessageHolder extends RecyclerView.ViewHolder {
        final TextView txtMessage;
        final TextView tvName;
        final TextView tvDesc;
        final TextView tvPrice;
        final TextView btnView;
        MessageHolder(@NonNull View itemView) {
            super(itemView);
            txtMessage = itemView.findViewById(R.id.txtMessage);
            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
