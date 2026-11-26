/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : CartActivity.java
 * Description : Écran du panier : articles fictifs affichés via ListView et ArrayAdapter, total calculé, commande et actualisation
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private final List<String> cartLines = new ArrayList<>();
    private final List<Double> cartPrices = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private TextView tvTotal;
    private int cartTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_cart);
        toolbar.setNavigationOnClickListener(v -> finish());

        tvTotal = findViewById(R.id.tvTotal);
        ListView listCart = findViewById(R.id.listCart);

        // Articles fictifs initiaux
        addLine(getString(R.string.product_cream_name), 129, 1);
        addLine(getString(R.string.product_shampoo_name), 89, 1);

        // Article éventuellement ajouté depuis ProductDetailsActivity
        String productName = getIntent().getStringExtra("product_name");
        double productPrice = getIntent().getDoubleExtra("product_price", 0);
        int productQty = getIntent().getIntExtra("product_qty", 1);
        if (productName != null && productPrice > 0) {
            addLine(productName, productPrice, productQty);
        }

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, cartLines);
        listCart.setAdapter(adapter);
        updateTotal();

        // Clic sur un article : le retire du panier et actualise l'affichage
        listCart.setOnItemClickListener((parent, view, position, id) -> {
            cartTotal -= cartPrices.remove(position).intValue();
            cartLines.remove(position);
            adapter.notifyDataSetChanged();
            updateTotal();
            Toast.makeText(this, R.string.cart_item_removed, Toast.LENGTH_SHORT).show();
        });

        Button btnCheckout = findViewById(R.id.btnCheckout);
        btnCheckout.setOnClickListener(v -> {
            if (cartLines.isEmpty()) {
                Toast.makeText(this, R.string.cart_empty, Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, OrdersActivity.class);
            intent.putExtra("order_total", cartTotal);
            startActivity(intent);
            cartLines.clear();
            cartPrices.clear();
            cartTotal = 0;
            adapter.notifyDataSetChanged();
            updateTotal();
            Toast.makeText(this, R.string.toast_order_placed, Toast.LENGTH_SHORT).show();
        });

        Button btnClearCart = findViewById(R.id.btnClearCart);
        btnClearCart.setOnClickListener(v -> {
            cartLines.clear();
            cartPrices.clear();
            cartTotal = 0;
            adapter.notifyDataSetChanged();
            updateTotal();
        });
    }

    private void addLine(String name, double price, int qty) {
        int lineTotal = (int) (price * qty);
        cartLines.add(getString(R.string.cart_item_line, name, lineTotal));
        cartPrices.add((double) lineTotal);
        cartTotal += lineTotal;
    }

    private void updateTotal() {
        tvTotal.setText(getString(R.string.cart_total, cartTotal));
    }
}
