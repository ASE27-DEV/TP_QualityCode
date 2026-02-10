# RPG Vulnérable

Ce projet est une application de jeu de rôle (RPG) simplifiée, conçue à des fins pédagogiques pour illustrer des concepts de sécurité et de performance dans le développement d'applications web.

## Description

L'application permet aux joueurs de combattre des monstres, de gagner de l'expérience, de collecter des objets et d'améliorer leur personnage. Elle est construite avec Spring Boot et utilise une base de données H2 en mémoire.

## Fonctionnalités

*   **Combat :** Attaquez des monstres manuellement ou automatiquement.
*   **Progression :** Gagnez de l'XP, montez de niveau et améliorez vos statistiques.
*   **Inventaire :** Collectez et utilisez des objets pour vous soigner ou infliger des dégâts.
*   **Logs :** Suivez l'historique des événements du jeu.

## Installation et Démarrage

1.  Clonez ce dépôt.
2.  Assurez-vous d'avoir Java 25 et Maven installés.
3.  Lancez l'application avec la commande :
    ```bash
    mvn spring-boot:run
    ```
4.  L'application sera accessible à l'adresse `http://localhost:8080`.

## Objectifs Pédagogiques

Ce projet contient volontairement des vulnérabilités et des problèmes de conception. Votre mission, si vous l'acceptez, est d'analyser le code source, d'identifier ces faiblesses et de proposer des améliorations.

**Pistes de réflexion :**

*   Analysez la manière dont les données sont stockées et manipulées.
*   Examinez les interactions avec la base de données.
*   Observez la gestion des requêtes HTTP et des entrées utilisateur.
*   Réfléchissez à la structure du code et à sa maintenabilité.

Bonne chasse aux bugs !
