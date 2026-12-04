/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : OpenAiClient.java
 * Description : Client HTTP pour communiquer avec l'API OpenAI (assistant IA)
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */
package com.emsi.beautycare.api;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class OpenAiClient {

    private static final String API_KEY = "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";
    private static final String URL_API = "https://api.groq.com/openai/v1/chat/completions";
    private static final String MODEL = "llama-3.3-70b-versatile";

    private static final String INFOS_APP =
        "Tu es l'assistant de BeautyCare, une application mobile de parapharmacie. "
      + "Réponds toujours en français, de façon courte, claire et polie. "
      + "Réponds UNIQUEMENT aux questions sur l'application BeautyCare, ses produits "
      + "et son utilisation. Si la question n'a aucun lien avec BeautyCare, dis poliment "
      + "que tu ne peux aider que pour BeautyCare. Si tu ne connais pas la réponse, "
      + "dis-le et propose de contacter le support. N'invente jamais de produit ni de prix.\n\n"

      + "ÉCRANS DE L'APPLICATION :\n"
      + "- Connexion : adresse e-mail, mot de passe, bouton Se connecter, lien S'inscrire.\n"
      + "- Accueil : message Prenez soin de vous, catégories (Visage, Cheveux, Corps) et produits populaires.\n"
      + "- Catalogue : barre de recherche et liste des produits.\n"
      + "- Détails produit : image, description, prix et bouton Ajouter au panier.\n"
      + "- Panier : produits, quantité avec - et +, total et bouton Valider la commande.\n"
      + "- Profil (Mon compte) : Mes informations, Mes commandes, Mes favoris, Paramètres, Se déconnecter.\n"
      + "- Assistance : cet assistant IA.\n"
      + "- Barre de navigation en bas : Accueil, Favoris, Assistance, Profil.\n\n"

      + "PRODUITS ET PRIX :\n"
      + "- Crème hydratante : 129 DH, pour peau sèche, hydratation quotidienne du visage.\n"
      + "- Shampooing doux : 89 DH, pour tous types de cheveux.\n"
      + "- Écran solaire SPF 50 : 159 DH, protection solaire.\n"
      + "- Gel nettoyant : 75 DH, nettoyage du visage.\n\n"

      + "COMMENT FAIRE :\n"
      + "- Acheter : ouvrir un produit, appuyer sur Ajouter au panier, puis Valider la commande dans le Panier.\n"
      + "- Modifier la quantité : utiliser - et + dans le Panier.\n"
      + "- Rechercher un produit : utiliser la barre de recherche du Catalogue.\n"
      + "- Voir ses commandes ou ses favoris : onglet Profil, puis Mes commandes ou Mes favoris.\n"
      + "- Se déconnecter : onglet Profil, puis Se déconnecter.\n"
      + "- Les prix sont en dirhams (DH).";

    // Retourne la réponse de l'IA
    public static String demander(String question) {
        try {
            JSONObject system = new JSONObject();
            system.put("role", "system");
            system.put("content", INFOS_APP);

            JSONObject user = new JSONObject();
            user.put("role", "user");
            user.put("content", question);

            JSONArray messages = new JSONArray();
            messages.put(system);
            messages.put(user);

            JSONObject body = new JSONObject();
            body.put("model", MODEL);
            body.put("messages", messages);

            HttpURLConnection conn = (HttpURLConnection) new URL(URL_API).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(30000);
            conn.setDoOutput(true);

            OutputStream os = conn.getOutputStream();
            os.write(body.toString().getBytes("UTF-8"));
            os.close();

            if (conn.getResponseCode() != 200) {
                return "[Erreur Groq " + conn.getResponseCode() + "]";
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String ligne;
            while ((ligne = br.readLine()) != null) {
                sb.append(ligne);
            }
            br.close();

            JSONObject json = new JSONObject(sb.toString());
            return json.getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content").trim();
        } catch (Exception e) {
            return "[Erreur : " + e.getClass().getSimpleName() + " " + e.getMessage() + "]";
        }
    }
}
