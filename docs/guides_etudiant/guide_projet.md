# Guide pas-à-pas : Cycle complet d'une fonctionnalité (Kanban → Git → Recette → `main`)

Ce guide décrit **l'enchaînement exact des actions** à réaliser à chaque fois que vous développez une fonctionnalité ou corrigez un bug dans le projet **Respawn Arena**.

---

## Vue d'ensemble du cycle

1. **Kanban :** Je prends **1 carte** et je la passe dans `En cours`.
2. **Git :** Je crée une **branche dédiée** depuis `main` à jour.
3. **Code :** Je développe en respectant l'architecture MVC-DAO et la Javadoc, avec des **commits réguliers**.
4. **Pull Request & Test :** J'ouvre une **PR** vers `main` et je crée une Issue **Cas de test** assignée à un coéquipier.
5. **Recette croisée :** Mon coéquipier relit le code, teste l'application et valide (`OK`) ou ouvre un **Rapport d'anomalie** (`KO`).
6. **Fusion :** Une fois tout validé, la PR est fusionnée sur `main` et la carte passe automatiquement dans `Terminé`.

---

## Phase 1 : Prise en charge sur le Kanban (GitHub Projects)

1. Ouvrez l'onglet **Projects** de votre dépôt GitHub et affichez le tableau **Kanban**.
2. Choisissez une tâche disponible dans la colonne **`À faire (Backlog)`**.
3. Ouvrez la carte, cliquez sur **Assignees** (à droite) et sélectionnez **votre nom**.
   > *Règle WIP : Vous ne pouvez avoir qu'**une seule carte** assignée dans la colonne `En cours` à la fois.*
4. Faites glisser la carte dans la colonne **`En cours`**.
5. Notez le **numéro de l'Issue** affiché en haut (exemple : `#7`).

---

## Phase 2 : Création de la branche dédiée (VS Code / Terminal)

**La règle d'or du travail collaboratif : on ne code jamais directement sur la branche `main`. La branche `main` est le « coffre-fort » du projet ; elle ne doit contenir que du code fonctionnel, relu et testé.**

#### Récupérer la dernière version propre du projet

Avant de commencer une nouvelle tâche, assurez-vous d'avoir les dernières modifications validées par vos coéquipiers :

1. Basculez sur la branche principale :
   ```bash
   git checkout main 
   ```

2. Téléchargez les dernières mises à jour depuis GitHub :
   ```bash
   git pull origin main 
   ```

#### Créer votre branche dédiée

Créez une branche isolée pour votre tâche (en utilisant les préfixes `feat/` pour une fonctionnalité, `fix/` pour un bug, ou `docs/` pour la documentation) :
   ```bash
   git checkout -b feat/crud-articles 
   ```

_(Dans VS Code : cliquez tout en bas à gauche sur `main` $\rightarrow$ Créer une branche $\rightarrow$ saisissez `feat/crud-articles.`)_

## Phase 3 : Coder et enregistrer régulièrement (Commits atomiques)

Développez votre fonctionnalité sur cette branche et faites de petits enregistrements réguliers à chaque étape terminée :

1. Ajoutez les fichiers modifiés et créez un commit avec un message clair :
   ```bash
   git add .
   git commit -m "feat(dao): ajout de la methode insererArticle"
   ```

2. Envoyez votre branche sur GitHub (sauvegarde distante) :
   ```bash
   git push -u origin feat/crud-articles
   ```

_(Répétez `git add`, `git commit` et `git push` autant de fois que nécessaire pendant la séance.)_

## Phase 4 : Ouvrir une Pull Request (Demande de fusion)

#### Ouvrir la Pull Request (Côté Développeur)

Une fois la fonctionnalité codée et poussée sur sa branche (feat/...), le développeur ouvre la Pull Request sur GitHub :
   - Cliquer sur Compare & pull request.
   - Indiquer dans la description : Closes #<numéro_issue_kanban> (pour fermer la carte de développement lors de la fusion).
   - Désigner un coéquipier dans Reviewers (pour la relecture du code).
   - Ne pas cliquer sur Merge (la fusion reste bloquée tant que le test n'est pas validé).

#### Demander la recette (Côté Développeur)

1. Sur la page GitHub de votre dépôt, cliquez sur l'onglet Issues (en haut à gauche), puis sur le bouton vert New issue.

2. GitHub vous propose deux modèles : cliquez sur Get started en face de Cas de test (Recette croisée).

3. Remplissez la fiche de test :
   - Titre : Indiquez l'identifiant du test et la fonctionnalité (ex. [TEST-03] Ajout d'un article avec stock valide).
   - Contexte : Renseignez le numéro de la Pull Request ou de la tâche liée (ex. PR #8).
   - Scénario : Décrivez les étapes exactes à suivre et le résultat attendu (ex. Saisir "Clavier RGB", prix "49.90", stock "10" $\rightarrow$ L'article apparaît dans le tableau et en base).

4. Assignez votre coéquipier : Dans la colonne de droite (Assignees), sélectionnez un autre membre du trinôme qui sera chargé de faire le test.

5. Cliquez sur Submit new issue.

#### Revue de code et Recette croisée (Côté Coéquipier)

Le coéquipier désigné effectue deux vérifications avant d'autoriser la fusion :

1. Revue de code sur GitHub (onglet Files changed) : Il vérifie le respect de l'architecture MVC-DAO (zéro SQL dans view), les conventions de nommage, la Javadoc et l'absence de catch vides.

2. Recette croisée sur son poste : Il récupère la branche pour tester l'application en conditions réelles :
   ``` bash
   git fetch origin
   git checkout feat/crud-articles
   ```

3. Il lance l'application et exécutez à la lettre les étapes décrites dans la fiche (test nominal + cas d'erreur : champ vide, prix négatif, etc.).

4. Il fait un Glisser-déposer de la capture d'écran dans un commentaire de l'Issue pour prouver le résultat obtenu.

#### Conclure le test (OK ou KO) (Côté Coéquipier)
Cas A — Le test passe sans erreur (OK) :
1. Cochez la case Validé (OK) dans la description de l'Issue.
2. Cliquez sur Close issue en bas de la page.
3. La fonctionnalité est officiellement validée : la Pull Request peut être fusionnée sur main et la carte Kanban passe dans Terminé (Done).

Cas B — Le test échoue (KO / Bug détecté) :
1. Laissez l'Issue de test ouverte (ne la fermez surtout pas !) et ajoutez le label bug ou un commentaire expliquant ce qui a échoué.
2. Ouvrez une nouvelle Issue (Issues $\rightarrow$ New issue) en choisissant cette fois le modèle Rapport d'anomalie (Bug).
3. Décrivez le bug (étapes pour reproduire, message d'erreur Java/SQL, résultat obtenu vs attendu) et assignez-la au développeur qui a écrit le code.
4. Une fois le bug corrigé par le développeur, vous fermez le Rapport d'anomalie, vous rejouez le Cas de test initial et, s'il passe, vous le fermez à son tour.

## Phase 5 : Fusionner sur main et nettoyer

Dès que le coéquipier a approuvé la Pull Request (Approve) et validé le Cas de test :
1. Cliquez sur le bouton vert Merge pull request, puis Confirm merge.
2. Cliquez sur Delete branch sur GitHub pour garder un dépôt propre.
3. Sur votre poste local, revenez sur main et récupérez le code fusionné :
   ```bash
   git checkout main
   git pull origin main
   ```

#### Mémo visuel (Cycle d'une branche)
```plaintext
main (stable) ──●───────────────────────────────────────●── (nouveau main stable)
                 \                                     /
                  └── feat/crud-articles ──●──●──●────┘
                                         (commits)  (PR + Revue + Test OK)
```
