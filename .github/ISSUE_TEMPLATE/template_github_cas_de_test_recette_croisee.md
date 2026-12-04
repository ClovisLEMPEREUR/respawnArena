---
name: "[Recette] Cas de test croisé"
about: Fiche de validation fonctionnelle ou sécurité exécutée par un coéquipier
title: "[TEST-XX] Nom de la fonctionnalité testée"
labels: ["recette"]
assignees: []
---

## 1. Identification du test
- **Lot concerné :** Lot 1 / Lot 2 / Lot 3
- **Type de test :** Nominal / Cas limite (erreur saisie) / Sécurité (`respawn_app` ou PBKDF2)
- **Issue / PR développée par :** @pseudo_developpeur
- **Test exécuté par (Recette croisée) :** @pseudo_testeur
- **Date d'exécution :** JJ/MM/AAAA

## 2. Préconditions
*Décrire l'état initial requis avant de lancer le test (ex. base réinitialisée avec `respawn_v2.sql`, utilisateur connecté avec le rôle `CAISSIER`, stock de l'article #2 à `5`).*
- [ ] Base de données à jour
- [ ] Branche `main` (ou PR associée) récupérée en local

## 3. Scénario de test (Étapes à reproduire)
1. Lancer l'application (`App.java` ou `RespawnArena.jar`).
2. Naviguer vers...
3. Saisir les données suivantes : `...`
4. Cliquer sur le bouton `...`

## 4. Résultats
- **Résultat attendu :** *Décrire précisément le comportement attendu (message affiché, mise à jour en base, blocage SQL...). Commencer par ce que le système doit faire.*
- **Résultat obtenu :** *Décrire ce qui s'est réellement passé lors du test.*

## 5. Preuve d'exécution
*Glisser-déposer ici une capture d'écran de l'interface graphique ou du retour terminal / MySQL.*

---

## Verdict de la recette
- [ ] **OK — Validé** (Le comportement est conforme, la tâche Kanban associée peut passer en `Terminé`)
- [ ] **KO — Non validé** (Une anomalie a été détectée $\rightarrow$ ouvrir une issue `Rapport d'anomalie` et lier son numéro ici : `#...`)