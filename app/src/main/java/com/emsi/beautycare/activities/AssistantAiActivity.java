/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : AssistantAiActivity.java
 * Description : Activité de l'assistant IA : affiche la conversation, envoie les messages, génère les réponses et propose des produits
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.MessageAdapter;
import com.emsi.beautycare.models.Message;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AssistantAiActivity extends AppCompatActivity {

    private static final String TAG = "CycleVie";
    private static final String KEY_MESSAGES = "messages";
    private static final String KEY_DRAFT = "draft";

    private final List<Message> messages = new ArrayList<>();
    private MessageAdapter adapter;
    private RecyclerView recyclerMessages;
    private EditText editMessage;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assistant_ai);

        recyclerMessages = findViewById(R.id.recyclerMessages);
        editMessage = findViewById(R.id.editMessage);
        ImageButton btnSend = findViewById(R.id.btnSend);

        adapter = new MessageAdapter(messages);
        LinearLayoutManager lm = new LinearLayoutManager(this);
        lm.setStackFromEnd(true);
        recyclerMessages.setLayoutManager(lm);
        recyclerMessages.setAdapter(adapter);

        if (savedInstanceState != null) {
            // Restauration de la conversation après rotation
            ArrayList<String> saved = savedInstanceState.getStringArrayList(KEY_MESSAGES);
            if (saved != null) {
                for (String entry : saved) {
                    int sep = entry.indexOf('\u0001');
                    int type = Integer.parseInt(entry.substring(0, sep));
                    messages.add(new Message(entry.substring(sep + 1), type));
                }
                adapter.notifyDataSetChanged();
                if (!messages.isEmpty()) {
                    recyclerMessages.scrollToPosition(messages.size() - 1);
                }
            }
            editMessage.setText(savedInstanceState.getString(KEY_DRAFT, ""));
        } else {
            addMessage(getString(R.string.ai_greeting), Message.TYPE_BOT);
        }

        btnSend.setOnClickListener(v -> sendMessage(editMessage.getText().toString().trim()));

        editMessage.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage(editMessage.getText().toString().trim());
                return true;
            }
            return false;
        });

        setupChip(R.id.chipOrder, getString(R.string.ai_chips_order));
        setupChip(R.id.chipReturns, getString(R.string.ai_chips_returns));
        setupChip(R.id.chipAdvice, getString(R.string.ai_chips_advice));

        // Barre de navigation (Assistance active)
        findViewById(R.id.nav_assistance).setSelected(true);
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
        findViewById(R.id.nav_fav).setOnClickListener(v -> {
            startActivity(new Intent(this, ProductsActivity.class));
            finish();
        });
        findViewById(R.id.nav_assistance).setOnClickListener(v -> { /* deja sur cette page */ });
        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });
    }

    private void setupChip(int id, String text) {
        TextView chip = findViewById(id);
        chip.setOnClickListener(v -> sendMessage(text));
    }

    // 1 message envoyé = 1 réponse du bot (garde uniquement le dernier échange)
    private void sendMessage(String text) {
        if (text.isEmpty()) return;
        messages.clear();
        messages.add(new Message(text, Message.TYPE_USER));
        adapter.notifyDataSetChanged();
        editMessage.setText("");
        handler.removeCallbacksAndMessages(null);

        // Afficher l'indicateur de typing
        messages.add(new Message("", Message.TYPE_TYPING));
        adapter.notifyItemInserted(messages.size() - 1);
        recyclerMessages.scrollToPosition(messages.size() - 1);

        handler.postDelayed(() -> {
            // Retirer l'indicateur de typing
            messages.remove(messages.size() - 1);
            adapter.notifyItemRemoved(messages.size());

            // Ajouter la réponse du bot
            messages.add(new Message(getBotReply(text), Message.TYPE_BOT));
            String product = suggestedProduct(text);
            if (product != null) {
                messages.add(new Message(product, Message.TYPE_PRODUCT));
            }
            adapter.notifyDataSetChanged();
            recyclerMessages.scrollToPosition(messages.size() - 1);
        }, 800);
    }

    private void addMessage(String text, int type) {
        messages.add(new Message(text, type));
        adapter.notifyItemInserted(messages.size() - 1);
        recyclerMessages.scrollToPosition(messages.size() - 1);
    }

    // Produit conseillé au format "nom|description|prix" pour la carte produit
    private String suggestedProduct(String input) {
        String s = input.toLowerCase(Locale.ROOT);
        if (s.contains("sèche") || s.contains("seche")
                || s.contains("crème") || s.contains("creme")) {
            return getString(R.string.ai_product_cream_card);
        } else if (s.contains("cheveux") || s.contains("shampo")) {
            return getString(R.string.ai_product_shampoo_card);
        }
        return null;
    }

    private String getBotReply(String input) {
        String s = input.toLowerCase(Locale.ROOT);
        if (s.contains("commande") || s.contains("livraison")) {
            return getString(R.string.ai_reply_order);
        } else if (s.contains("retour") || s.contains("rembours")) {
            return getString(R.string.ai_reply_returns);
        } else if (s.contains("sèche") || s.contains("seche")
                || s.contains("crème") || s.contains("creme")) {
            return getString(R.string.ai_reply_cream);
        } else if (s.contains("cheveux") || s.contains("shampo")) {
            return getString(R.string.ai_reply_shampoo);
        } else if (s.contains("conseil")) {
            return getString(R.string.ai_reply_advice);
        }
        return getString(R.string.ai_reply_unknown);
    }

    // Sauvegarde la conversation et le brouillon avant recréation (rotation, etc.)
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        ArrayList<String> data = new ArrayList<>();
        for (Message m : messages) {
            data.add(m.getType() + "\u0001" + m.getText());
        }
        outState.putStringArrayList(KEY_MESSAGES, data);
        outState.putString(KEY_DRAFT, editMessage.getText().toString());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "AssistantAiActivity : onDestroy()");
        handler.removeCallbacksAndMessages(null);
    }
}
