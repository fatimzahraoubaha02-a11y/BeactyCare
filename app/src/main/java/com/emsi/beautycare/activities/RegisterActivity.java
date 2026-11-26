/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : RegisterActivity.java
 * Description : Écran d'inscription : validation des champs et confirmation du mot de passe
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;



import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.button.MaterialButton;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        EditText etConfirm = findViewById(R.id.etConfirm);
        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        TextView tvLogin = findViewById(R.id.tvLogin);
        RadioGroup rgSkinType = findViewById(R.id.rgSkinType);

        btnRegister.setOnClickListener(v -> {
            String pass = etPassword.getText().toString();
            if (etName.getText().toString().trim().isEmpty()
                    || etEmail.getText().toString().trim().isEmpty()
                    || pass.isEmpty()) {
                Toast.makeText(this, R.string.toast_fill_fields, Toast.LENGTH_SHORT).show();
            } else if (!pass.equals(etConfirm.getText().toString())) {
                Toast.makeText(this, R.string.toast_password_mismatch, Toast.LENGTH_SHORT).show();
            } else {
                int checkedId = rgSkinType.getCheckedRadioButtonId();
                String skinType = null;
                if (checkedId == R.id.rbSkinDry) {
                    skinType = getString(R.string.skin_dry);
                } else if (checkedId == R.id.rbSkinOily) {
                    skinType = getString(R.string.skin_oily);
                } else if (checkedId == R.id.rbSkinMixed) {
                    skinType = getString(R.string.skin_mixed);
                }
                Intent intent = new Intent(this, HomeActivity.class);
                intent.putExtra("user_name", etName.getText().toString().trim());
                intent.putExtra("user_email", etEmail.getText().toString().trim());
                if (skinType != null) {
                    intent.putExtra("skin_type", skinType);
                }
                startActivity(intent);
                finish();
            }
        });

        tvLogin.setOnClickListener(v -> finish());
    }
}