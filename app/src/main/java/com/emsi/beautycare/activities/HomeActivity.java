/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : HomeActivity.java
 * Description : Écran d'accueil : catégories, produits populaires, accès à l'assistant IA et barre de navigation
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_home);

        // Message de bienvenue avec le nom ou l'e-mail transmis par Login/Register
        String userName = getIntent().getStringExtra("user_name");
        String userEmail = getIntent().getStringExtra("user_email");
        String who = userName != null ? userName : userEmail;
        if (who != null) {
            TextView tvGreeting = findViewById(R.id.tvGreeting);
            tvGreeting.setText(getString(R.string.home_welcome, who));
        }

        // Type de peau éventuellement transmis par RegisterActivity
        String skinType = getIntent().getStringExtra("skin_type");
        if (skinType != null) {
            TextView tvSubtitle = findViewById(R.id.tvSubtitle);
            tvSubtitle.setText(getString(R.string.home_subtitle_skin, skinType));
        }

        // Catégories -> écran des catégories
        TextView catFace = findViewById(R.id.catFace);
        TextView catHair = findViewById(R.id.catHair);
        TextView catBody = findViewById(R.id.catBody);
        View.OnClickListener openCategories = v ->
                startActivity(new Intent(this, CategoriesActivity.class));
        catFace.setOnClickListener(openCategories);
        catHair.setOnClickListener(openCategories);
        catBody.setOnClickListener(openCategories);
        findViewById(R.id.btnCategories).setOnClickListener(openCategories);

        // Assistant IA
        findViewById(R.id.btnAssistantAi).setOnClickListener(v ->
                startActivity(new Intent(this, AssistantAiActivity.class)));

        // Panier
        findViewById(R.id.btnCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        // Recherche + « Voir les produits » -> catalogue
        EditText etSearchHome = findViewById(R.id.etSearchHome);
        findViewById(R.id.btnViewProducts).setOnClickListener(v -> {
            Intent intent = new Intent(this, ProductsActivity.class);
            String query = etSearchHome.getText().toString().trim();
            if (!query.isEmpty()) {
                intent.putExtra("search", query);
            }
            startActivity(intent);
        });

        // Cartes « Populaires » -> détail produit
        openProduct(findViewById(R.id.cardCream),
                getString(R.string.product_cream_name),
                getString(R.string.product_cream_desc), 129);
        openProduct(findViewById(R.id.cardHair),
                getString(R.string.product_hair_name),
                getString(R.string.product_hair_desc), 89);

        // Barre du bas
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        nav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_fav) {
                startActivity(new Intent(this, ProductsActivity.class));
            } else if (item.getItemId() == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            }
            return true;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_refresh) {
            Toast.makeText(this, R.string.toast_refreshed, Toast.LENGTH_SHORT).show();
            recreate();
            return true;
        } else if (id == R.id.menu_about) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.about_title)
                    .setMessage(R.string.about_message)
                    .setPositiveButton(R.string.about_ok, null)
                    .show();
            return true;
        } else if (id == R.id.menu_logout) {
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
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void openProduct(View card, String name, String desc, double price) {
        card.setOnClickListener(v -> {
            Intent i = new Intent(this, ProductDetailsActivity.class);
            i.putExtra("name", name);
            i.putExtra("description", desc);
            i.putExtra("price", price);
            startActivity(i);
        });
    }
}