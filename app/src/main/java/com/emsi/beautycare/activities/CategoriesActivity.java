/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : CategoriesActivity.java
 * Description : Écran des catégories de produits : liste affichée via ListView et ArrayAdapter, ouvre le catalogue filtré
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CategoriesActivity extends AppCompatActivity {

    private final List<String> categories = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_categories);
        toolbar.setNavigationOnClickListener(v -> finish());

        categories.addAll(Arrays.asList(
                getString(R.string.category_face),
                getString(R.string.category_hair),
                getString(R.string.category_body)));

        ListView listCategories = findViewById(R.id.listCategories);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, categories);
        listCategories.setAdapter(adapter);

        listCategories.setOnItemClickListener((parent, view, position, id) -> {
            String category = categories.get(position);
            Intent intent = new Intent(this, ProductsActivity.class);
            intent.putExtra("category", category);
            startActivity(intent);
        });
    }
}
