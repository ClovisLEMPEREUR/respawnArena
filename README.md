# 🎮 Respawn Arena — Application de Gestion & Caisse Comptoir

Projet d'Atelier de Professionnalisation (BTS SIO 1re année — Option SLAM).

## 📁 Organisation du projet

* **`src/model/`** : Classes métiers représentant les données (`Article`, `Fournisseur`, `Utilisateur`, `Vente`).
* **`src/dao/`** : Classes d'accès aux données contenant uniquement les requêtes SQL (`PreparedStatement`).
* **`src/view/`** : Interfaces graphiques de l'application (Swing ou JavaFX).
* **`src/util/`** : Classes utilitaires (`ConnexionBDD`, `Securite`, `CalculStatistiquesArena`).
* **`sql/`** : Scripts de base de données (`respawn_existant.sql` fourni, `respawn_v2.sql` à produire).
* **`resources/`** : Ressources graphiques (logo et icônes).
* **`docs/`** : Documentation technique, guide utilisateur et cahier de recette.

## 🚀 Installation rapide sous VS Code

1. **Cloner le dépôt** de votre équipe en local :
   ```bash
   git clone <URL_DE_VOTRE_DEPOT>