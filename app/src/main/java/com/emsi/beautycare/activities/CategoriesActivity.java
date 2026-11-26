/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : CategoriesActivity.java
 * Description : Écran des catégories de produits avec accès au catalogue
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;

public class CategoriesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_categories);
        toolbar.setNavigationOnClickListener(v -> finish());

        TextView catFace = findViewById(R.id.catFace);
        TextView catHair = findViewById(R.id.catHair);
        TextView catBody = findViewById(R.id.catBody);

        catFace.setOnClickListener(v -> openProducts());
        catHair.setOnClickListener(v -> openProducts());
        catBody.setOnClickListener(v -> openProducts());
    }

    private void openProducts() {
        startActivity(new Intent(this, ProductsActivity.class));
    }
}
