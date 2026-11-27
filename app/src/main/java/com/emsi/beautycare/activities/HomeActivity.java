/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : HomeActivity.java
 * Description : Ecran d'accueil : categories, produits populaires, assistant IA, navigation
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.ProductAdapter;
import com.emsi.beautycare.models.Product;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Icone panier dans le header
        findViewById(R.id.btnCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        // Banniere promo
        findViewById(R.id.btnBanner).setOnClickListener(v ->
                startActivity(new Intent(this, ProductsActivity.class)));

        // Lien "Tout voir" categories
        findViewById(R.id.tvAllCategories).setOnClickListener(v ->
                startActivity(new Intent(this, CategoriesActivity.class)));

        // Lien "Tout voir" produits
        findViewById(R.id.tvAllProducts).setOnClickListener(v ->
                startActivity(new Intent(this, ProductsActivity.class)));

        // Produits populaires
        List<Product> popular = new ArrayList<>();
        popular.add(new Product("Creme hydratante", "Peau seche", 129, getString(R.string.category_face)));
        popular.add(new Product("Serum eclat",      "Peau terne", 189, getString(R.string.category_face)));

        RecyclerView rvPopular = findViewById(R.id.rvPopular);
        rvPopular.setLayoutManager(new LinearLayoutManager(this));
        rvPopular.setAdapter(new ProductAdapter(this, popular));

        // Carte Assistant IA
        findViewById(R.id.cardAssistant).setOnClickListener(v ->
                startActivity(new Intent(this, AssistantAiActivity.class)));

        // Barre de navigation — 4 onglets (Accueil actif)
        findViewById(R.id.nav_home).setSelected(true);
        findViewById(R.id.nav_home).setOnClickListener(v -> { /* deja sur cette page */ });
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
