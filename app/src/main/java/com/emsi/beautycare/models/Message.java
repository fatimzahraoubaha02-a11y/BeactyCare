/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : Message.java
 * Description : Modèle d'un message de conversation (utilisateur, assistant, fiche produit ou indicateur de typing)
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.models;

public class Message {
    public static final int TYPE_USER = 0;
    public static final int TYPE_BOT = 1;
    public static final int TYPE_PRODUCT = 3;
    public static final int TYPE_TYPING = 4;

    private final String text;
    private final int type;

    public Message(String text, int type) {
        this.text = text;
        this.type = type;
    }

    public String getText() { return text; }
    public int getType() { return type; }
}
