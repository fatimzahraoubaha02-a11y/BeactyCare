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
import android.widget.Button;
import android.widget.TextView;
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

        holder.btnView.setOnClickListener(v -> openDetails(p));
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
        Button btnView;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
