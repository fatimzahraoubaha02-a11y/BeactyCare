/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : ProductsActivity.java
 * Description : Ecran catalogue : affiche les produits dans un RecyclerView avec recherche
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.ProductAdapter;
import com.emsi.beautycare.models.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductsActivity extends AppCompatActivity {

    private static final String TAG = "CycleVie";
    private static final String KEY_SEARCH_TEXT = "search_text";

    private final List<Product> allProducts = new ArrayList<>();
    private final List<Product> displayedProducts = new ArrayList<>();
    private ProductAdapter adapter;
    private EditText etSearch;
    private String categoryFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, getString(R.string.cycle_event, "onCreate"));
        setContentView(R.layout.activity_products);

        // Header
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
        ImageView btnCart = findViewById(R.id.btnCart);
        btnCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));

        // Categorie eventuellement transmise par CategoriesActivity
        categoryFilter = getIntent().getStringExtra("category");

        allProducts.add(new Product("Creme hydratante",    "Peau seche",              129, getString(R.string.category_face)));
        allProducts.add(new Product("Serum eclat",         "Peau terne",              189, getString(R.string.category_face)));
        allProducts.add(new Product("Gel nettoyant",       "Peau grasse",              79, getString(R.string.category_face)));
        allProducts.add(new Product("Creme de nuit",       "Anti-age",                219, getString(R.string.category_face)));
        allProducts.add(new Product("Masque nourrissant",  "Peau seche",               99, getString(R.string.category_face)));
        allProducts.add(new Product("Shampooing doux",     "Tous types de cheveux",    89, getString(R.string.category_hair)));
        allProducts.add(new Product("Lait corps hydratant","Hydratation 24h",         110, getString(R.string.category_body)));
        displayedProducts.addAll(allProducts);

        RecyclerView rv = findViewById(R.id.rvProducts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this, displayedProducts);
        rv.setAdapter(adapter);

        etSearch = findViewById(R.id.etSearch);
        String searchExtra = getIntent().getStringExtra("search");
        if (searchExtra != null && !searchExtra.trim().isEmpty()) {
            etSearch.setText(searchExtra.trim());
        }
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { applyFilter(); }
            @Override public void afterTextChanged(android.text.Editable s) { }
        });

        if (savedInstanceState != null) {
            String savedSearch = savedInstanceState.getString(KEY_SEARCH_TEXT, "");
            etSearch.setText(savedSearch);
        }

        applyFilter();

        // Barre de navigation — 4 onglets (Favoris actif)
        findViewById(R.id.nav_fav).setSelected(true);
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
        findViewById(R.id.nav_fav).setOnClickListener(v -> { /* deja sur cette page */ });
        findViewById(R.id.nav_assistance).setOnClickListener(v -> {
            startActivity(new Intent(this, AssistantAiActivity.class));
            finish();
        });
        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });
    }

    private void applyFilter() {
        String query = etSearch.getText().toString().trim().toLowerCase(Locale.ROOT);
        displayedProducts.clear();
        for (Product p : allProducts) {
            boolean categoryOk = categoryFilter == null || categoryFilter.equals(p.getCategory());
            if (categoryOk && (query.isEmpty()
                    || p.getName().toLowerCase(Locale.ROOT).contains(query)
                    || p.getDescription().toLowerCase(Locale.ROOT).contains(query))) {
                displayedProducts.add(p);
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_SEARCH_TEXT, etSearch.getText().toString());
    }

    @Override protected void onRestart() { super.onRestart(); logLC("onRestart"); }
    @Override protected void onStart()   { super.onStart();   logLC("onStart");   }
    @Override protected void onResume()  { super.onResume();  logLC("onResume");  }
    @Override protected void onPause()   { super.onPause();   logLC("onPause");   }
    @Override protected void onStop()    { super.onStop();    logLC("onStop");    }
    @Override protected void onDestroy() { super.onDestroy(); logLC("onDestroy"); }

    private void logLC(String method) {
        String msg = getString(R.string.cycle_event, method);
        Log.d(TAG, msg);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
