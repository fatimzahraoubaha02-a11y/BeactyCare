/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : ProductAdapter.java
 * Description : Adaptateur qui affiche la liste des produits à l'aide de item_product.xml, ouvre le détail au clic et propose un menu contextuel
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.activities.ProductDetailsActivity;
import com.emsi.beautycare.models.Product;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final Context context;
    private final List<Product> list;

    public ProductAdapter(Context context, List<Product> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = list.get(position);
        holder.tvName.setText(p.getName());
        holder.tvDesc.setText(p.getDescription());
        holder.tvPrice.setText(context.getString(R.string.price_dh, (int) p.getPrice()));

        holder.itemView.setOnClickListener(v -> openDetails(p));

        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, v);
            popup.getMenuInflater().inflate(R.menu.popup_product_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.popup_view_details) {
                    openDetails(p);
                } else if (id == R.id.popup_add_fav) {
                    Toast.makeText(context,
                            context.getString(R.string.toast_added_fav, p.getName()),
                            Toast.LENGTH_SHORT).show();
                } else if (id == R.id.popup_share) {
                    Toast.makeText(context,
                            context.getString(R.string.toast_shared, p.getName()),
                            Toast.LENGTH_SHORT).show();
                }
                return true;
            });
            popup.show();
        });
    }

    private void openDetails(Product p) {
        Intent i = new Intent(context, ProductDetailsActivity.class);
        i.putExtra("name", p.getName());
        i.putExtra("description", p.getDescription());
        i.putExtra("price", p.getPrice());
        context.startActivity(i);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDesc, tvPrice;
        ImageButton btnMore;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}
