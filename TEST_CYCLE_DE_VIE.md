# Test du cycle de vie — Bloc 6 (beautyCare)

Activité de démonstration : **ProductsActivity** (TAG Logcat : `CycleVie`).
Le chatbot (`ChatbotActivity`) sauvegarde aussi la conversation et le brouillon à la rotation.

## Prérequis

- Lancer l'application sur un émulateur/appareil.
- Ouvrir **Logcat** dans Android Studio et filtrer avec : `tag:CycleVie`
  (ou dans la barre de recherche Logcat taper `CycleVie`).
- Repérer le bouton **Home** (navigation système) et le bouton **Retour**.

## Scénario 1 — Appui sur Home puis retour

1. Ouvrir l'écran Catalogue (`ProductsActivity`).
2. Observer les Toasts et les logs à l'ouverture.
3. Appuyer sur **Home** : l'activité passe en arrière-plan.
4. Revenir à l'application (icône BeautyCare ou bouton multitâche).

**Logs attendus (Logcat, filtre `CycleVie`) :**

```
ProductsActivity : onCreate()
ProductsActivity : onStart()
ProductsActivity : onResume()
ProductsActivity : onPause()     ← appui sur Home
ProductsActivity : onStop()
ProductsActivity : onRestart()   ← retour dans l'app
ProductsActivity : onStart()
ProductsActivity : onResume()
```

> À noter : `onDestroy()` n'apparaît PAS — l'activité n'est pas détruite, juste arrêtée.

## Scénario 2 — Rotation de l'écran (pivot)

1. Dans `ProductsActivity`, choisir une option dans le Spinner de tri
   (ex : « Prix croissant ») et taper un texte dans la barre de recherche
   (ex : `crème`).
2. Faire pivoter l'appareil (ou Ctrl+← / Ctrl+→ dans l'émulateur).

**Logs attendus :**

```
ProductsActivity : onPause()
ProductsActivity : onStop()
ProductsActivity : onSaveInstanceState()   (sauvegarde implicite, pas de Log dédié)
ProductsActivity : onDestroy()             ← l'activité est détruite puis recréée
ProductsActivity : onCreate()              ← nouvelle instance (rotation)
ProductsActivity : onStart()
ProductsActivity : onResume()
```

**Vérifications fonctionnelles :**

- Le Spinner affiche toujours la position choisie.
- Le texte de la barre de recherche est conservé.
- La liste reste filtrée selon le texte ET triée selon l'option choisie
  (l'écran `res/layout-land/activity_products.xml` est utilisé en paysage,
  avec les mêmes ids `etSearch`, `spSort`, `recyclerProducts`).
- `onDestroy()` de l'ancienne instance ET `onCreate()` de la nouvelle
  apparaissent tous les deux dans Logcat → preuve de la recréation.

## Scénario 3 — Appui sur Retour (fermeture)

1. Dans `ProductsActivity`, appuyer sur le bouton **Retour** du système.

**Logs attendus :**

```
ProductsActivity : onPause()
ProductsActivity : onStop()
ProductsActivity : onDestroy()
```

> `onDestroy()` apparaît : l'activité est réellement terminée (pas de recréation).

## Scénario 4 — ChatbotActivity (rotation)

1. Ouvrir l'assistant IA, envoyer un message (ex : « conseil ») pour créer un échange.
2. Éventuellement taper un brouillon sans l'envoyer.
3. Faire pivoter l'écran.

**Vérifications :**

- La conversation (message utilisateur + réponse du bot) est conservée.
- Le brouillon du champ de saisie est conservé.
- Dans Logcat (filtre `CycleVie`) : `ChatbotActivity : onDestroy()`
  puis l'activité est recréée avec l'état restauré via `onSaveInstanceState`.

## Récapitulatif des callbacks

| Événement                        | Méthodes appelées (dans l'ordre)                          |
|----------------------------------|------------------------------------------------------------|
| Ouverture de l'activité          | onCreate → onStart → onResume                              |
| Appui sur Home                   | onPause → onStop                                            |
| Retour depuis Home               | onRestart → onStart → onResume                              |
| Rotation (changement config)     | onPause → onStop → onDestroy → onCreate → onStart → onResume |
| Bouton Retour / finish()         | onPause → onStop → onDestroy                                |
