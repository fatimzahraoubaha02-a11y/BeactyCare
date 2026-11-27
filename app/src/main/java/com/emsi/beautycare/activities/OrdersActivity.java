/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : OrdersActivity.java
 * Description : Ecran des commandes : historique via RecyclerView, filtre par statut
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.ProductAdapter;
import com.emsi.beautycare.models.Product;
import java.util.ArrayList;
import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        // Header retour
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Liste des commandes (affichées comme produits pour réutiliser l'adaptateur)
        RecyclerView rvOrders = findViewById(R.id.rvOrders);
        rvOrders.setLayoutManager(new LinearLayoutManager(this));

        List<Product> orders = new ArrayList<>();
        orders.add(new Product("Commande #1042", "12 nov. 2026 · 2 articles", 288, "En cours"));
        orders.add(new Product("Commande #1031", "28 oct. 2026 · 1 article",  129, "Livree"));
        orders.add(new Product("Commande #1017", "03 oct. 2026 · 3 articles", 407, "Livree"));

        rvOrders.setAdapter(new ProductAdapter(this, orders));

        // Barre de navigation — 4 onglets (Profil actif)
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
}
