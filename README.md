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

## 🚀 Démarrage Rapide (Séance 1)

Suivez ces **10 étapes** dans l'ordre dès le début de la séance pour mettre en place votre environnement de travail collaboratif et votre base de données :

1. **Accepter l'invitation GitHub :** Ouvrez vos e-mails (ou vos notifications GitHub) et cliquez sur **Join `sio1-respawn-2026`**.
2. **Accéder au dépôt de votre équipe :** Rendez-vous sur `github.com/sio1-respawn-2026` et ouvrez **`RespawnArena-EquipeX`**.
3. **Copier l'URL du dépôt :** Cliquez sur le bouton vert **`<> Code`** et copiez le lien HTTPS.
4. **Cloner le projet dans VS Code :** Ouvrez VS Code $\rightarrow$ `Ctrl+Shift+P` $\rightarrow$ **`Git: Clone`** $\rightarrow$ collez l'URL et choisissez votre dossier de travail.
5. **Initialiser la BDD avec le compte `root` :** Récupérez l'IP, le port et le mot de passe `root` de votre conteneur Docker auprès de l'enseignant.
6. **Consulter la règle du jeu :** Gardez ouvert le fichier **`docs/methodologie_qualite_et_deploiement.md`** pour travailler efficacement.
7. **Consulter le guide pas à pas:** Le fichier **`docs/guide_projet.md`** vous présente pas à pas les actions de suivi projet.