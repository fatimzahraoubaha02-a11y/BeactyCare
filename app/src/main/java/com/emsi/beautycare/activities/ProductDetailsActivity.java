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

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.Calendar;
import java.util.Locale;

public class ProductDetailsActivity extends AppCompatActivity {

    private static final String KEY_QUANTITY = "quantity";
    private static final String KEY_DELIVERY_DATE = "delivery_date";
    private static final String KEY_DELIVERY_TIME = "delivery_time";

    private TextView tvDelivery;
    private String deliveryDate;
    private String deliveryTime;
    private double productPrice;
    private int quantity = 1;
    private TextView tvQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        String name = getIntent().getStringExtra("name");
        String desc = getIntent().getStringExtra("description");
        double price = getIntent().getDoubleExtra("price", 0);
        productPrice = price;

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(name != null ? name : getString(R.string.title_product_details));
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tvName)).setText(name);
        ((TextView) findViewById(R.id.tvDesc)).setText(desc);
        ((TextView) findViewById(R.id.tvPrice)).setText(
                getString(R.string.price_dh, (int) price));

        tvDelivery = findViewById(R.id.tvDelivery);
        tvQty = findViewById(R.id.tvQty);
        if (savedInstanceState != null) {
            quantity = savedInstanceState.getInt(KEY_QUANTITY, 1);
            deliveryDate = savedInstanceState.getString(KEY_DELIVERY_DATE);
            deliveryTime = savedInstanceState.getString(KEY_DELIVERY_TIME);
            updateDeliveryText();
        }
        tvQty.setText(String.valueOf(quantity));

        findViewById(R.id.btnQtyMinus).setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQty.setText(String.valueOf(quantity));
            }
        });
        findViewById(R.id.btnQtyPlus).setOnClickListener(v -> {
            quantity++;
            tvQty.setText(String.valueOf(quantity));
        });

        findViewById(R.id.btnPickDate).setOnClickListener(v -> showDatePicker());
        findViewById(R.id.btnPickTime).setOnClickListener(v -> showTimePicker());

        findViewById(R.id.btnAddCart).setOnClickListener(v ->
                confirmAddToCart(name));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        Calendar now = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    deliveryDate = String.format(Locale.FRANCE,
                            "%02d/%02d/%d", dayOfMonth, month + 1, year);
                    updateDeliveryText();
                },
                now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
        dialog.getDatePicker().setMinDate(System.currentTimeMillis());
        dialog.show();
    }

    private void showTimePicker() {
        TimePickerDialog dialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    deliveryTime = String.format(Locale.FRANCE, "%02d:%02d", hourOfDay, minute);
                    updateDeliveryText();
                }, 12, 0, true);
        dialog.show();
    }

    private void updateDeliveryText() {
        if (deliveryDate != null && deliveryTime != null) {
            tvDelivery.setText(getString(R.string.delivery_format, deliveryDate, deliveryTime));
        } else if (deliveryDate != null) {
            tvDelivery.setText(getString(R.string.delivery_date_only, deliveryDate));
        }
    }

    private void confirmAddToCart(String name) {
        String message = getString(R.string.confirm_add_cart_message, name);
        if (deliveryDate != null && deliveryTime != null) {
            message += "\n" + getString(R.string.delivery_format, deliveryDate, deliveryTime);
        } else if (deliveryDate != null) {
            message += "\n" + getString(R.string.delivery_date_only, deliveryDate);
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.confirm_add_cart_title)
                .setMessage(message)
                .setPositiveButton(R.string.confirm, (dialog, which) -> {
                    Toast.makeText(this, R.string.added_to_cart, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, CartActivity.class);
                    intent.putExtra("product_name", name);
                    intent.putExtra("product_price", productPrice);
                    intent.putExtra("product_qty", quantity);
                    startActivity(intent);
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_QUANTITY, quantity);
        outState.putString(KEY_DELIVERY_DATE, deliveryDate);
        outState.putString(KEY_DELIVERY_TIME, deliveryTime);
    }
}
