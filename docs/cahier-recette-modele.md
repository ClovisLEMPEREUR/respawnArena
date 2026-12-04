# 📋 Cahier de Recette — Respawn Arena

**Équipe :** *[Noms des membres du trinôme]*  
**Date de validation :** *[JJ/MM/2026]*

| ID Test | Module / Fonctionnalité | Préconditions | Action réalisée | Résultat attendu | Résultat obtenu | Statut (OK/KO) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **T-01** | Authentification valide | Compte `MANAGER` existant en BDD | Saisir identifiant et mot de passe valides puis cliquer sur *Connexion* | Ouverture du tableau de bord avec accès complet aux onglets | | |
| **T-02** | Authentification invalide | Aucune | Saisir un mot de passe erroné | Message d'erreur explicite, accès refusé | | |
| **T-03** | Droits d'accès `STAFF` | Connecté avec un compte `STAFF` | Vérifier les menus disponibles | Onglets Administration / Stats masqués ou désactivés | | |
| **T-04** | Ajout d'un article | Connecté en `MANAGER` | Remplir le formulaire article avec des données valides et valider | Article enregistré en BDD et affiché dans le tableau | | |
| **T-05** | Contrôle de saisie article | Connecté en `MANAGER` | Saisir un prix négatif ou un libellé vide | Blocage de l'enregistrement et message d'alerte | | |
| **T-06** | Alerte visuelle de stock | Article avec `stock <= seuil_alerte` | Afficher la liste des articles | Ligne ou badge mis en évidence (orange/rouge) | | |
| **T-07** | Encaissement multi-articles | Panier avec 2 articles différents | Cliquer sur *Valider l'encaissement* | Enregistrement en BDD (`vente` + `ligne_vente`) et décrémentation des stocks | | |
| **T-08** | Blocage stock insuffisant | Article avec stock = 1 | Tenter d'ajouter une quantité de 2 au panier | Blocage avec message d'erreur « Stock insuffisant » | | |
| **T-09** | Sécurité Injection SQL | Écran de connexion | Saisir `' OR '1'='1` dans le champ identifiant | Connexion rejetée (requête protégée par `PreparedStatement`) | | |
| **T-10** | Statistiques financières | Ventes enregistrées en BDD | Ouvrir le tableau de bord Manager | Calcul exact du CA TTC, panier moyen et taux de marge | | |
| **T-11** | Moindre privilège BDD | Connexion via le compte de service `respawn_app` | Tenter d'executer un `DROP TABLE article` avec le compte de service | Accès refusé par MySQL ( `DROP command denied to user 'respawn_app'`) | | |
| **T-12** | Intégrité comptable SGBD | Connexion via le compte de service `respawn_app` | Tenter d'exécuter DELETE FROM vente WHERE id = 1; | MySQL renvoie DELETE command denied to user 'respawn_app'@'172.16.107.%' for table 'vente' | | |