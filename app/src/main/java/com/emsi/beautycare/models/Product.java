/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : Product.java
 * Description : Modèle d'un produit (nom, description, prix, catégorie)
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.models;

public class Product {
    private final String name;
    private final String description;
    private final double price;
    private final String category;

    public Product(String name, String description, double price, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
}