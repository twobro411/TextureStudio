# Texture Studio — première étape

Mod client Fabric pour Minecraft Java 1.21.11 (Java 21).

## Fonctionnalités présentes dans cette première base
- Ouverture du menu avec `Maj droite`.
- Barre de recherche.
- Filtres par catégories.
- Sélection d'un élément dans la liste.
- Le pack de textures vanilla est indiqué comme pack actif.

## Compilation
La compilation doit être faite avec Gradle et une connexion Internet, car Loom et les dépendances Minecraft/Fabric doivent être téléchargés.

Depuis ce dossier, exécuter :

```bash
gradle build
```

Le fichier compilé sera créé dans `build/libs/texture-studio-0.1.0.jar`.

Prérequis : JDK 21 et Gradle 9.2 ou une version compatible avec Fabric Loom 1.14.

## Installation
Copier le JAR compilé dans `.minecraft/mods` avec Fabric Loader et Fabric API correspondant à Minecraft 1.21.11.

## État
Ce dossier contient le code source et les ressources du mod. Le JAR n'a pas encore été compilé ni testé en jeu. La machine de création doit pouvoir télécharger les dépendances Gradle pour produire un JAR Fabric installable.
