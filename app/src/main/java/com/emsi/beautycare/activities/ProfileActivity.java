/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : ProfileActivity.java
 * Description : Écran du profil utilisateur : informations personnelles et menu d'options via ListView et ArrayAdapter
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
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import java.util.ArrayList;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Menu profil
        findViewById(R.id.menuOrders).setOnClickListener(v ->
                startActivity(new Intent(this, OrdersActivity.class)));

        findViewById(R.id.menuFavorites).setOnClickListener(v ->
                Toast.makeText(this, getString(R.string.profile_favorites), Toast.LENGTH_SHORT).show());

        findViewById(R.id.menuAddresses).setOnClickListener(v ->
                Toast.makeText(this, "Adresses de livraison", Toast.LENGTH_SHORT).show());

        findViewById(R.id.menuAssistant).setOnClickListener(v ->
                startActivity(new Intent(this, AssistantAiActivity.class)));

        // Bouton panier
        findViewById(R.id.btnCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        // Déconnexion
        findViewById(R.id.btnLogout).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.logout_title)
                        .setMessage(R.string.logout_message)
                        .setPositiveButton(R.string.yes, (dialog, which) -> {
                            Intent intent = new Intent(this, LoginActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                        })
                        .setNegativeButton(R.string.no, null)
                        .show());

        // Barre de navigation — 4 onglets (Profil actif)
        findViewById(R.id.nav_profile).setSelected(true);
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
        findViewById(R.id.nav_profile).setOnClickListener(v -> { /* déjà sur cette page */ });
    }
}
