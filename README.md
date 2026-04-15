# RPG Vulnérable

Ce projet est une application de jeu de rôle (RPG) simplifiée, conçue pour illustrer des concepts de sécurité et de performance dans le développement d'applications web.

## Description

L'application permet aux joueurs de combattre des monstres, de gagner de l'expérience, de collecter des objets et d'améliorer leur personnage. Elle est construite avec Spring Boot et utilise une base de données H2 en mémoire.

## Fonctionnalités

- **Combat :** Attaquez des monstres manuellement ou automatiquement.
- **Progression :** Gagnez de l'XP, montez de niveau et améliorez vos statistiques.
- **Inventaire :** Collectez et utilisez des objets pour vous soigner ou infliger des dégâts.
- **Logs :** Suivez l'historique des événements du jeu.

## Installation et Démarrage

1.  Clonez ce dépôt.
2.  Assurez-vous d'avoir Java 25 et Maven installés.
3.  Lancez l'application avec la commande :
    ```bash
    mvn spring-boot:run
    ```
4.  L'application sera accessible à l'adresse `http://localhost:8080`.

## Objectifs Pédagogiques

Ce projet contient volontairement des vulnérabilités et des problèmes de conception. Votre mission est d'analyser le code source, d'identifier ces faiblesses et de proposer des améliorations.

Bonne chasse aux bugs !

## Installation avec Docker Compose (SonarQube)

### Concepts clés

- **Persistance :** Utilisation d'une base PostgreSQL pour conserver vos données.
- **Volumes :** Stockage des plugins et des logs en dehors du conteneur.
- **Isolation :** Communication interne sécurisée entre SonarQube et sa base de données.

### Objectif

Déployer une instance SonarQube fonctionnelle accessible sur `http://localhost:9000`.

### Attention - Configuration système

- **Linux & WSL2 (Windows)**

  Elasticsearch nécessite une limite de mémoire virtuelle plus élevée. Lancez cette commande sur votre hôte (ou dans votre terminal WSL) :

  ```bash
  sudo sysctl -w vm.max_map_count=524288
  ```

- **macOS (Unix)**

  Il n'y a généralement pas de configuration système requise. Assurez-vous simplement que Docker dispose d'au moins 4 Go de RAM dans ses réglages.

- **Windows (Docker Desktop)**

  Si vous utilisez le moteur WSL2, la commande Linux ci-dessus s'applique. Si SonarQube ne démarre pas (logs `max virtual memory areas vm.max_map_count [65530] is too low`), ouvrez un PowerShell et lancez :

  ```powershell
  wsl -d docker-desktop -u root sysctl -w vm.max_map_count=524288
  ```

### Validation

1.  Lancez la stack :
    ```bash
    docker compose up -d
    ```
2.  Vérifiez que les conteneurs sont `Up` :
    ```bash
    docker compose ps
    ```
3.  Accédez à l'interface via votre navigateur : `http://localhost:9000`

Identifiants par défaut SonarQube : `admin` / `admin` (changement du mot de passe demandé à la première connexion).


### Commande Pour lancer l'analyse Sonar sans télécharger Maven

export SONAR_TOKEN='sqa_545a39ef6d46632bcce247638efcfb865c3653e5'
docker run --rm
--add-host=host.docker.internal:host-gateway
-e SONAR_TOKEN
-v "$PWD":/workspace
-w /workspace
maven:3.9-eclipse-temurin-25
mvn -B clean verify sonar:sonar
-Dsonar.host.url=http://host.docker.internal:9000
-Dsonar.token=$SONAR_TOKEN
-Dsonar.projectKey=com.epsi:rpg
-Dsonar.projectName=RPG