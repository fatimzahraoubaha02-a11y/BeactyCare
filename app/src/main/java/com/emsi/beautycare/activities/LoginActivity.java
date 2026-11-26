/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : LoginActivity.java
 * Description : Écran de connexion : validation des champs et navigation vers l'accueil ou l'inscription
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        TextView tvRegister = findViewById(R.id.tvRegister);
        CheckBox cbRemember = findViewById(R.id.cbRemember);
        cbRemember.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, R.string.toast_remembered, Toast.LENGTH_SHORT).show();
            }
        });

        btnLogin.setOnClickListener(v -> {
            if (etEmail.getText().toString().trim().isEmpty()
                    || etPassword.getText().toString().isEmpty()) {
                Toast.makeText(this, R.string.toast_fill_fields, Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("user_email", etEmail.getText().toString().trim());
            startActivity(intent);
            finish();
        });

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}