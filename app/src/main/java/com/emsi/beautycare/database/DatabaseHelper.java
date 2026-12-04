/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : DatabaseHelper.java
 * Description : Gestionnaire de base de données SQLite pour les messages et la FAQ de l'assistant IA
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */
package com.emsi.beautycare.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "assistance.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE message (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "auteur TEXT NOT NULL, texte TEXT NOT NULL)");
        db.execSQL("CREATE TABLE faq (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "mot_cle TEXT NOT NULL, reponse TEXT NOT NULL)");

        ajouterFaqDansDb(db, "commande", "Votre commande est en préparation. Livraison sous 2 à 3 jours.");
        ajouterFaqDansDb(db, "retour", "Vous pouvez retourner un produit sous 14 jours depuis Profil > Mes commandes.");
        ajouterFaqDansDb(db, "crème", "Pour une peau sèche, je vous conseille la Crème hydratante (129 DH).");
        ajouterFaqDansDb(db, "cheveux", "Essayez notre Shampooing doux (89 DH), adapté à tous types de cheveux.");
        ajouterFaqDansDb(db, "solaire", "Notre Écran solaire SPF 50 (159 DH) protège votre peau au quotidien.");
        ajouterFaqDansDb(db, "paiement", "Vous pouvez payer par carte bancaire ou à la livraison.");
        ajouterFaqDansDb(db, "conseil", "Dites-moi votre type de peau ou de cheveux et je vous recommande un produit.");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 : aucune migration nécessaire.
    }

    private void ajouterFaqDansDb(SQLiteDatabase db, String motCle, String reponse) {
        ContentValues v = new ContentValues();
        v.put("mot_cle", motCle);
        v.put("reponse", reponse);
        db.insert("faq", null, v);
    }

    // ----- INSERT -----
    public long ajouterMessage(String auteur, String texte) {
        ContentValues v = new ContentValues();
        v.put("auteur", auteur);
        v.put("texte", texte);
        return getWritableDatabase().insert("message", null, v);
    }

    // ----- SELECT -----
    public Cursor afficherMessages() {
        return getReadableDatabase().rawQuery(
                "SELECT id AS _id, auteur, texte FROM message ORDER BY id", null);
    }

    // ----- DELETE -----
    public int supprimerMessage(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("message", "id = ?", new String[]{String.valueOf(id)});
    }

    // ----- Réponse du bot : on parcourt la table faq -----
    public String trouverReponse(String question) {
        String q = question.toLowerCase();

        // Salutations (fonctionnent sans modifier la base)
        if (q.contains("bonjour") || q.contains("salut") || q.contains("bonsoir")
                || q.contains("hello") || q.contains("salam")) {
            return "Bonjour ! Je suis l'assistant BeautyCare. Comment puis-je vous aider ?";
        }
        if (q.contains("merci")) {
            return "Avec plaisir ! N'hésitez pas si vous avez d'autres questions.";
        }

        String reponse = "Je peux vous aider sur les produits, les commandes, "
                + "le panier et votre compte. Posez-moi votre question.";

        Cursor c = getReadableDatabase().rawQuery("SELECT mot_cle, reponse FROM faq", null);
        while (c.moveToNext()) {
            String motCle = c.getString(c.getColumnIndexOrThrow("mot_cle"));
            if (q.contains(motCle)) {
                reponse = c.getString(c.getColumnIndexOrThrow("reponse"));
                break;
            }
        }
        c.close();
        return reponse;
    }
}
