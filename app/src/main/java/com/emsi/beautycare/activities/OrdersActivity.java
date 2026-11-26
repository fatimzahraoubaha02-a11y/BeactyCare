/*
 * Projet : BeautyCare - Application mobile de parapharmacie
 * Fichier : OrdersActivity.java
 * Description : Écran des commandes : historique fictif via ListView et ArrayAdapter, ajout depuis le panier, suivi du statut
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    private final List<String> orderLines = new ArrayList<>();
    private final List<Integer> orderTotals = new ArrayList<>();
    private final List<Boolean> orderDelivered = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private int orderCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.title_orders);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Commandes fictives initiales
        addOrder(258, false);
        addOrder(184, true);

        // Commande éventuellement passée depuis CartActivity
        int newTotal = getIntent().getIntExtra("order_total", -1);
        if (newTotal > 0) {
            addOrder(newTotal, false);
        }

        // Récapitulatif de commande (données fictives)
        ((android.widget.TextView) findViewById(R.id.tvSubtotal))
                .setText(getString(R.string.price_dh, 200));
        ((android.widget.TextView) findViewById(R.id.tvShipping))
                .setText(getString(R.string.price_dh, 25));
        ((android.widget.TextView) findViewById(R.id.tvOrderTotal))
                .setText(getString(R.string.price_dh, 225));

        ListView listOrders = findViewById(R.id.listOrders);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, orderLines);
        listOrders.setAdapter(adapter);

        // Clic sur une commande : change son statut et actualise l'affichage
        listOrders.setOnItemClickListener((parent, view, position, id) -> {
            orderDelivered.set(position, !orderDelivered.get(position));
            refreshOrderLine(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this,
                    orderDelivered.get(position)
                            ? getString(R.string.order_status_delivered)
                            : getString(R.string.order_status_new),
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void addOrder(int total, boolean delivered) {
        orderCount++;
        orderTotals.add(total);
        orderDelivered.add(delivered);
        orderLines.add(buildLine(orderCount, total, delivered));
    }

    private String buildLine(int number, int total, boolean delivered) {
        String status = delivered
                ? getString(R.string.order_status_delivered)
                : getString(R.string.order_status_new);
        return getString(R.string.order_line, number, total, status);
    }

    private void refreshOrderLine(int position) {
        // Le numéro de commande correspond à sa position + 1 dans cet affichage fictif
        orderLines.set(position, buildLine(position + 1,
                orderTotals.get(position), orderDelivered.get(position)));
    }
}
