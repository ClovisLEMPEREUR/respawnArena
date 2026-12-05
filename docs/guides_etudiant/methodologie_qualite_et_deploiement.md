# Méthodes de travail, Qualité et Déploiement — Projet Respawn Arena

La réussite de ce projet repose autant sur la qualité technique du code produit que sur la rigueur de votre organisation en équipe. Les pratiques ci-dessous sont obligatoires tout au long des trois lots et feront l'objet d'une évaluation dédiée.

## 1. Pilotage de projet via Kanban (GitHub Projects)

Dès la création de votre dépôt à partir du modèle, vous devez mettre en place un tableau Kanban sur **GitHub Projects** comportant quatre colonnes :

* **`À faire (Backlog)`**
* **`En cours`**
* **`En revue / Recette`**
* **`Terminé (Done)`**

### Règles de gestion

* **Découpage atomique :** Chaque fonctionnalité des Lots 1, 2 et 3 doit être découpée en tâches unitaires (*Issues*) réalisables en 1 h à 2 h maximum.
* **Limitation du travail en cours (WIP) :** Chaque membre du trinôme ne peut s'assigner qu'**une seule tâche à la fois** dans la colonne `En cours`.
* **Traçabilité :** Une tâche ne bascule dans `Terminé` qu'après fusion de son code sur la branche principale et validation du test associé.

## 2. Workflow Git collaboratif (Branches & Pull Requests)

Afin d'éviter les conflits de fusion et de garantir la stabilité de l'application, vous appliquerez un flux de travail inspiré du **GitHub Flow** :

* **Intégrité de `main` :** Aucun développement direct sur la branche `main`. Celle-ci doit contenir à tout moment une version qui compile et s'exécute sans erreur.
* **Branches dédiées :** Chaque carte Kanban donne lieu à une branche nommée explicitement selon sa nature :
  * `feat/...` pour une nouvelle fonctionnalité (ex. `feat/crud-articles`)
  * `fix/...` pour une correction de bug (ex. `fix/calcul-stats`)
  * `docs/...` pour la documentation ou la recette (ex. `docs/guide-installation`)
* **Commits réguliers et atomiques :** Chaque séance de travail doit donner lieu à des commits fréquents accompagnés de messages clairs décrivant l'action réalisée (ex. `feat(dao): ajout de la methode supprimerArticle`).
* **Revue de code par les pairs (*Pull Request*) :** Avant toute fusion vers `main`, ouvrez une *Pull Request* contenant la mention `Closes #<numéro_issue>`. Un autre membre du trinôme doit relire le code (vérification de l'architecture, du nommage et de la Javadoc) avant d'approuver la fusion.

## 3. Standards d'implémentation et Robustesse

Tout code intégré au dépôt doit respecter les exigences de qualité logicielle suivantes :

* **Découplage strict MVC-DAO :** Aucune instruction SQL ni aucun import `java.sql.*` ne doit apparaître dans les classes du package `view`.
* **Conventions de nommage :**
  * `PascalCase` pour les noms de classes (ex. `ArticleDAO`)
  * `lowerCamelCase` pour les attributs, variables et méthodes (ex. `prixUnitaireHT`, `listerTous()`)
  * `SNAKE_CASE` majuscule pour les constantes (ex. `ITERATIONS`)
* **Documentation Javadoc :** Toutes les classes et méthodes publiques des packages `model`, `dao` et `util` doivent être documentées en Javadoc (`@param`, `@return`, `@throws`) et la documentation HTML générée dans `docs/javadoc/` sans erreur.
* **Gestion des ressources et des exceptions :** Utilisation systématique du `try-with-resources` pour les accès JDBC (`Connection`, `PreparedStatement`, `ResultSet`). **Aucun bloc `catch` vide n'est toléré** : les erreurs techniques doivent être journalisées et l'interface graphique doit afficher un message explicite à l'utilisateur en cas de saisie invalide.

## 4. Assurance Qualité et Recette croisée (GitHub Issues)

Une fonctionnalité n'est jamais validée par celui qui l'a développée. Toute la recette est gérée directement via les formulaires d'*Issues* du dépôt ( sur GitHub, l'onglet Issues $\rightarrow$ New issue de votre dépôt) :

* **Fiches de test (`[Recette] Cas de test croisé`) :** Chaque fonctionnalité livrée doit faire l'objet d'au moins un cas nominal et un cas d'erreur/sécurité (champ vide, valeur négative, stock insuffisant, tentative d'action interdite par le compte SQL `respawn_app`). Le testeur croisé renseigne les résultats et glisse une **capture d'écran** comme preuve avant de cocher le verdict `OK`.
* **Fiches d'anomalie (`[Bug] Rapport d'anomalie`) :** En cas d'échec d'un test ou lors du débogage de `CalculStatistiquesArena` (Lot 3), une issue `bug` est ouverte. Le développeur y consigne la **cause racine identifiée** et lie la Pull Request corrective avant validation de non-régression par un coéquipier.

## 5. Livrable de déploiement (`release/`)

En fin de Lot 3, la solution doit être packagée pour être installable sur un poste client vierge sans nécessiter l'ouverture d'un environnement de développement :

* **Archive exécutable :** Génération de `RespawnArena.jar` accompagné de ses dépendances (`lib/`) et d'un script de lancement (`lancer_respawn.bat` ou `.sh`).
* **Script de base de données clé en main :** Fichier `respawn_v2.sql` exécutable en une seule passe (création du schéma, des tables, du compte de service `respawn_app` avec droits granulaires et insertion du jeu d'essai).
* **Guide d'installation (`docs/guide_installation.md`) :** Procédure pas à pas permettant de déployer la base de données, de configurer l'accès et de démarrer l'application.

## Critères d'acceptation d'une tâche (*Definition of Done*)

Avant de déplacer une carte dans la colonne **`Terminé (Done)`**, vérifiez systématiquement les 5 points suivants :

* [ ] **Code :** La fonctionnalité est développée sur sa branche dédiée et respecte le découplage MVC-DAO ainsi que les règles de sécurité (requêtes préparées, compte `respawn_app`, hachage PBKDF2).
* [ ] **Documentation :** La Javadoc des méthodes créées ou modifiées est rédigée et à jour.
* [ ] **Revue :** La *Pull Request* a été relue et validée par un coéquipier puis fusionnée sur `main`.
* [ ] **Test :** L'issue `[Recette] Cas de test croisé` associée est validée (`OK` avec capture d'écran) par un coéquipier.
* [ ] **Stabilité :** La branche `main` compile et s'exécute sans erreur ni régression.