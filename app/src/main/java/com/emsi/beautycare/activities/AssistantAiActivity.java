/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : AssistantAiActivity.java
 * Description : Activité de l'assistant IA : affiche la conversation, envoie les messages, génère les réponses
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */
package com.emsi.beautycare.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.emsi.beautycare.R;
import com.emsi.beautycare.api.OpenAiClient;
import com.emsi.beautycare.database.DatabaseHelper;

public class AssistantAiActivity extends AppCompatActivity {

    DatabaseHelper databaseHelper;
    SimpleCursorAdapter adapter;
    EditText edtMessage;
    ListView listMessages;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_assistant_ai);

        databaseHelper = new DatabaseHelper(this);
        edtMessage = findViewById(R.id.editMessage);
        listMessages = findViewById(R.id.listMessages);

        // Afficher les messages avec SimpleCursorAdapter (comme dans le cours)
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2,
                databaseHelper.afficherMessages(),
                new String[]{"auteur", "texte"},
                new int[]{android.R.id.text1, android.R.id.text2}, 0);
        listMessages.setAdapter(adapter);

        // Bouton envoyer
        findViewById(R.id.btnSend).setOnClickListener(v -> envoyer());

        // Les 3 boutons rapides  
        findViewById(R.id.chipOrder).setOnClickListener(v -> {
            edtMessage.setText("commande");
            envoyer();
        });
        findViewById(R.id.chipReturns).setOnClickListener(v -> {
            edtMessage.setText("retour");
            envoyer();
        });
        findViewById(R.id.chipAdvice).setOnClickListener(v -> {
            edtMessage.setText("conseil");
            envoyer();
        });
    }

    private void envoyer() {
        final String texte = edtMessage.getText().toString().trim();
        if (texte.isEmpty()) {
            return;
        }
        databaseHelper.ajouterMessage("Vous", texte);
        edtMessage.setText("");
        actualiserListe();

        // L'appel Internet doit se faire hors du thread principal
        new Thread(() -> {
            String reponse = OpenAiClient.demander(texte);
            // Si erreur OpenAI ou pas de réponse, on utilise la FAQ SQLite
            if (reponse == null || reponse.startsWith("[Erreur")) {
                reponse = databaseHelper.trouverReponse(texte);
            }
            final String r = reponse;
            runOnUiThread(() -> {
                databaseHelper.ajouterMessage("Assistant", r);
                actualiserListe();
            });
        }).start();
    }

    private void actualiserListe() {
        adapter.changeCursor(databaseHelper.afficherMessages());
        listMessages.setSelection(adapter.getCount() - 1);
    }

    @Override
    protected void onDestroy() {
        if (adapter != null) adapter.changeCursor(null);
        if (databaseHelper != null) databaseHelper.close();
        super.onDestroy();
    }
}