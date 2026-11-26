# BeautyCare - Application Mobile de Parapharmacie

## Description
BeautyCare est une application mobile Android de parapharmacie qui permet aux utilisateurs de découvrir et d'acheter des produits de soins beauté. L'application offre une interface intuitive avec un assistant IA pour conseiller les utilisateurs et faciliter leurs achats.

## Fonctionnalités

### 🏠 Écran d'Accueil
- Message de bienvenue personnalisé
- Catégories de produits (Visage, Cheveux, Corps)
- Produits populaires
- Recherche rapide
- Accès au panier et à l'assistant IA

### 🛍️ Catalogue Produits
- Affichage de tous les produits avec images
- Filtrage par catégorie
- Tri par prix et nom
- Recherche textuelle
- Détail de chaque produit

### 🤖 Assistant IA
- Chat conversationnel
- Conseils personnalisés selon le type de peau
- Recommandations de produits
- Suivi des commandes
- Informations sur les retours

### 🛒 Panier
- Ajout/suppression de produits
- Calcul automatique du total
- Validation des commandes
- Historique des commandes

### 👤 Profil Utilisateur
- Informations personnelles
- Historique des commandes
- Paramètres et préférences

### 💳 Navigation
- Barre de navigation inférieure avec 4 onglets :
  - Accueil
  - Favoris/Produits
  - Assistance IA
  - Profil

## Technologies Utilisées

- **Langage** : Java
- **Framework** : Android SDK
- **Bibliothèques** :
  - Material Design Components
  - RecyclerView
  - BottomNavigationView
  - AlertDialog

## Structure du Projet

```
BeautyCare2/
├── app/
│   ├── src/main/
│   │   ├── java/com/emsi/beautycare/
│   │   │   ├── activities/          # Écrans de l'application
│   │   │   ├── adapters/            # Adaptateurs RecyclerView
│   │   │   ├── models/              # Modèles de données
│   │   │   └── utils/               # Utilitaires
│   │   └── res/
│   │       ├── layout/              # Fichiers XML des layouts
│   │       ├── drawable/            # Images et drawable
│   │       ├── values/              # Strings, colors, themes
│   │       └── menu/                # Menus XML
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Installation

1. Cloner le dépôt :
```bash
git clone https://github.com/fatimzahraoubaha02-a11y/BeautyCare.git
```

2. Ouvrir le projet dans Android Studio

3. Synchroniser Gradle

4. Compiler et exécuter sur un émulateur ou un appareil Android

## Configuration

- **Min SDK** : 24
- **Target SDK** : 34
- **Compile SDK** : 34

## Écrans de l'Application

| Écran | Description |
|-------|-------------|
| Splash | Écran de démarrage |
| Login | Connexion utilisateur |
| Register | Inscription utilisateur |
| Home | Page d'accueil avec catégories et produits |
| Products | Catalogue complet avec recherche et tri |
| ProductDetails | Détail d'un produit |
| Cart | Panier d'achat |
| Orders | Historique des commandes |
| Categories | Liste des catégories |
| Profile | Profil utilisateur |
| AssistantAI | Chat avec l'assistant IA |

## Design

L'application utilise un design moderne avec :
- Couleurs pastel (rose, violet)
- Material Design 3
- Icônes vectorielles
- Animations fluides
- Interface responsive

## Fonctionnalités Futures

- Paiement en ligne
- Notifications push
- Programme de fidélité
- Avis et notes produits
- Intégration avec des API externes
- Mode hors-ligne

## Auteur

- **Fatima Zahra Oubaha**

## Licence

Ce projet est sous licence MIT.
