

Application Android développée avec **Jetpack Compose** dans le cadre du Chapitre 7

## Description

Lemonade est une application simple et interactive qui simule la préparation d'une
citronnade. L'utilisateur clique sur les images à l'écran pour avancer d'une étape
à l'autre, jusqu'à obtenir un verre de citronnade... puis recommencer !

## Fonctionnement

1. **Le citronnier** — L'utilisateur appuie sur le citronnier pour sélectionner un citron.
2. **Le citron** — L'utilisateur doit appuyer plusieurs fois sur le citron pour le presser.
   Le nombre de pressions nécessaires est généré aléatoirement entre 2 et 4 (inclus) à
   chaque partie, et s'affiche à l'écran pour indiquer combien de clics il reste à faire.
3. **La citronnade** — Une fois le citron pressé, un verre de citronnade apparaît.
   L'utilisateur appuie dessus pour la boire.
4. **Le verre vide** — L'utilisateur appuie sur le verre vide pour recommencer le cycle
   depuis le citronnier.

## Aperçu de l'interface

- Une **bande jaune** en haut de l'écran avec le titre "Lemonade" centré.
- Un **fond blanc** pour le reste de l'écran.
- Un **bouton vert clair** aux coins légèrement arrondis contenant l'image de l'étape
  en cours.
- Un **texte noir** sous le bouton qui décrit l'action à faire (et le nombre de
  pressions restantes pendant l'étape du citron).


## Technologies utilisées

- Kotlin
- Jetpack Compose (Material 3)
- Android Studio

## Configuration requise

- SDK minimum : 24
- Nom du package : `com.example.lemonade`

