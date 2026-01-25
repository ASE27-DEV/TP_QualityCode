# Projet Bibliothèque - Audit et Refactoring

La version de Java utilisée est Java 25.

Ce projet est une application de gestion de bibliothèque développée avec Spring Boot. Elle a été conçue pour contenir des erreurs, des failles de sécurité et des mauvaises pratiques de développement.

## Objectifs de l'exercice

Votre mission est d'auditer le code existant pour identifier les problèmes et proposer des améliorations. Voici les axes principaux :

## Structure du projet

- `src/main/java/library/controller/LibraryController.java` : Contient les endpoints API. Attention à la méthode `processOverdueLoans`.
- `src/main/java/library/service/PenaltyService.java` : Service de calcul de pénalités et d'envoi d'emails.
- `src/main/java/library/service/StatsService.java` : Service de statistiques.
- `src/main/java/library/model/` : Les entités de données.

## Instructions

1. Faite un repo dans votre espace, soit sur gitlab soit sur github.
2. Analysez le code et listez les problèmes trouvés.
3. Créez une branche `refactoring`.
4. Appliquez vos corrections et améliorations.
5. Vérifiez que l'application compile et fonctionne correctement.
