/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : CartActivity.java
 * Description : Ecran du panier : articles, quantites, total, commande
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.ProductAdapter;
import com.emsi.beautycare.models.Product;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private final List<Product> cartItems = new ArrayList<>();
    private TextView tvSubtotal, tvShipping, tvTotal;
    private static final int SHIPPING = 30;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Header retour
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvShipping = findViewById(R.id.tvShipping);
        tvTotal    = findViewById(R.id.tvTotal);

        RecyclerView rvCart = findViewById(R.id.rvCart);
        rvCart.setLayoutManager(new LinearLayoutManager(this));

        // Articles initiaux
        cartItems.add(new Product("Creme hydratante", "Peau seche", 129, "Visage"));
        cartItems.add(new Product("Serum eclat",      "Peau terne", 129, "Visage"));

        // Article éventuellement ajouté depuis ProductDetailsActivity
        String productName  = getIntent().getStringExtra("product_name");
        double productPrice = getIntent().getDoubleExtra("product_price", 0);
        if (productName != null && productPrice > 0) {
            cartItems.add(new Product(productName, "", productPrice, ""));
        }

        ProductAdapter adapter = new ProductAdapter(this, cartItems);
        rvCart.setAdapter(adapter);
        updateTotals();

        // Bouton Commander
        findViewById(R.id.btnCheckout).setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, R.string.cart_empty, Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(this, OrdersActivity.class));
            Toast.makeText(this, R.string.toast_order_placed, Toast.LENGTH_SHORT).show();
        });

        // Barre de navigation — 4 onglets
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
        findViewById(R.id.nav_fav).setOnClickListener(v -> {
            startActivity(new Intent(this, ProductsActivity.class));
            finish();
        });
        findViewById(R.id.nav_assistance).setOnClickListener(v -> {
            startActivity(new Intent(this, AssistantAiActivity.class));
            finish();
        });
        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });
    }

    private void updateTotals() {
        int subtotal = 0;
        for (Product p : cartItems) subtotal += (int) p.getPrice();
        int total = subtotal + SHIPPING;
        tvSubtotal.setText(subtotal + " DH");
        tvShipping.setText(SHIPPING + " DH");
        tvTotal.setText(total + " DH");
    }
}
