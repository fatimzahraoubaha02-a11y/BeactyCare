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
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private final List<String> options = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_profile);
        toolbar.setNavigationOnClickListener(v -> finish());

        options.addAll(Arrays.asList(
                getString(R.string.profile_orders),
                getString(R.string.profile_favorites),
                getString(R.string.profile_logout)));

        ListView listOptions = findViewById(R.id.listOptions);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, options);
        listOptions.setAdapter(adapter);

        listOptions.setOnItemClickListener((parent, view, position, id) -> {
            String option = options.get(position);
            if (option.equals(getString(R.string.profile_orders))) {
                startActivity(new Intent(this, OrdersActivity.class));
            } else if (option.equals(getString(R.string.profile_logout))) {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, option, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
