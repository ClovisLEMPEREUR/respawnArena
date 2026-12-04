---
name: "[Bug] Rapport d'anomalie"
about: Signaler un dysfonctionnement (recette ou débogage Lot 3) et tracer sa résolution
title: "[BUG-XX] Description courte de l'anomalie"
labels: ["bug"]
assignees: []
---

## 1. Contexte de découverte
- **Origine :** Recette croisée (Issue `#...`) / Audit de code Lot 3 (`CalculStatistiquesArena`)
- **Sévérité :**
  - [ ] **Bloquante** (Crash de l'application, exception non gérée, faille de sécurité)
  - [ ] **Majeure** (Calcul faux, donnée mal enregistrée en base)
  - [ ] **Mineure** (Défaut d'affichage, message utilisateur peu clair)
- **Rapporté par :** @pseudo_testeur
- **Assigné pour correction à :** @pseudo_developpeur

## 2. Symptôme observé & Reproduction
**Étapes pour reproduire le bug :**
1. ...
2. ...

**Comportement constaté (et trace d'erreur éventuelle) :**
```text
Coller ici le message d'erreur Java (StackTrace) ou l'erreur SQL le cas échéant
```

**Comportement attendu :**
*Décrire ce qui aurait dû se produire.*

---

## 3. Diagnostic et Résolution *(À compléter par le développeur)*
- **Classe(s) et méthode(s) impactée(s) :** `ex. util/CalculStatistiquesArena.java -> calculerChiffreAffaires()`
- **Cause racine identifiée :** *Expliquer brièvement pourquoi le bug se produisait (ex. division entière au lieu d'un `double`, condition inversée `>` au lieu de `<`, requête SQL sans `WHERE`).*
- **Correctif apporté (PR) :** Résolu dans la Pull Request `#...`

## 4. Validation de non-régression *(À compléter par le testeur)*
- [ ] Le bug initial ne se reproduit plus.
- [ ] Les autres fonctionnalités liées continuent de fonctionner normalement.
- [ ] Test validé le `JJ/MM/AAAA` par @pseudo_testeur.