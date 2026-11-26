/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : MessageAdapter.java
 * Description : Adaptateur RecyclerView qui affiche les messages (bulles de chat et cartes produit)
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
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
        if (holder.txtMessage != null) {
            holder.txtMessage.setText(messages.get(position).getText());
        }
    }

    @Override
    public int getItemCount() { return messages.size(); }

    static class MessageHolder extends RecyclerView.ViewHolder {
        final TextView txtMessage;
        MessageHolder(@NonNull View itemView) {
            super(itemView);
            txtMessage = itemView.findViewById(R.id.txtMessage);
        }
    }
}
