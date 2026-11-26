/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : ProfileActivity.java
 * Description : Écran du profil utilisateur : informations personnelles et accès aux commandes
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

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_profile);
        toolbar.setNavigationOnClickListener(v -> finish());

        TextView tvOrders = findViewById(R.id.tvOrders);
        tvOrders.setOnClickListener(v ->
                startActivity(new Intent(this, OrdersActivity.class)));
    }
}
