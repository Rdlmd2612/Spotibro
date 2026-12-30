# 🎵 Spotibro

Un lecteur audio de bureau inspiré de Spotify, développé en **Java** avec **JavaFX**, permettant d'écouter une bibliothèque musicale locale accompagnée des pochettes d'albums.

## ✨ Fonctionnalités

- **Lecteur audio intégré** : Lecture de pistes audio au format MP3 (`javafx.scene.media`).
- **Affichage visuel** : Association dynamique de chaque morceau avec sa pochette d'album (`pochette1.jpg` à `pochette6.jpg`).
- **Bibliothèque embarquée** : Contient **6 pistes audio** prêtes à l'écoute dès le lancement (`musique1.mp3` à `musique6.mp3`).
- **Interface graphique moderne** : Conçue avec JavaFX et FXML.

## 🛠️ Technologies utilisées

- **Langage** : Java
- **Framework UI & Audio** : JavaFX (`javafx-controls`, `javafx-fxml`, `javafx-media`)
- **Outil de build** : Apache Maven (avec Maven Wrapper inclus)

## 📋 Prérequis

- **JDK** (Java Development Kit) installé (version 17 ou supérieure recommandée).
- Aucune installation préalable de Maven n'est requise grâce aux scripts `mvnw` inclus.

## 🚀 Installation et lancement

1. **Cloner le dépôt**
   ```bash
   git clone https://github.com
   cd Spotibro
   ```

2. **Lancer l'application avec Maven Wrapper**

   - **Sur Linux / macOS :**
     ```bash
     ./mvnw clean javafx:run
     ```
   - **Sur Windows (PowerShell ou CMD) :**
     ```cmd
     mvnw.cmd clean javafx:run
     ```

   *(Alternativement, ouvre le projet dans **IntelliJ IDEA** ou **Eclipse** en tant que projet Maven et exécute la classe `Launcher.java`).*

## 📁 Structure du projet

```text
Spotibro/
├── src/main/
│   ├── java/
│   │   ├── module-info.java
│   │   └── com/example/spotibro/
│   │       ├── Launcher.java           # Point d'entrée de l'application
│   │       ├── HelloApplication.java   # Logique principale et gestion du lecteur audio
│   │       └── HelloController.java    # Contrôleur de l'interface FXML
│   └── resources/
│       ├── com/example/spotibro/
│       │   └── hello-view.fxml         # Vue principale de l'application
│       ├── musiques/                   # Fichiers audio (.mp3)
│       └── pochettes/                  # Visuels et couvertures d'albums (.jpg)
├── mvnw / mvnw.cmd                     # Scripts Maven Wrapper
└── pom.xml                             # Configuration et dépendances Maven
```

## 📄 Licence

Ce projet est libre d'utilisation à des fins éducatives et personnelles.
