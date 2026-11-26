/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : ProductDetailsActivity.java
 * Description : Écran de détail d'un produit avec bouton ajouter au panier
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;

public class ProductDetailsActivity extends AppCompatActivity {

    private double productPrice;
    private String productName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        productName = getIntent().getStringExtra("name");
        String desc = getIntent().getStringExtra("description");
        productPrice = getIntent().getDoubleExtra("price", 0);

        ((TextView) findViewById(R.id.tvName)).setText(productName);
        ((TextView) findViewById(R.id.tvDesc)).setText(desc);
        ((TextView) findViewById(R.id.tvPrice)).setText(
                getString(R.string.price_dh, (int) productPrice));

        findViewById(R.id.btnAddCart).setOnClickListener(v -> {
            Toast.makeText(this, R.string.added_to_cart, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, CartActivity.class);
            intent.putExtra("product_name", productName);
            intent.putExtra("product_price", productPrice);
            intent.putExtra("product_qty", 1);
            startActivity(intent);
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
