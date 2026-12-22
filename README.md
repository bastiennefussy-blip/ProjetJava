# Morpion en Java
Jeu du morpion en console : à deux joueurs, ou contre l'ordinateur (niveau facile ou impossible).

## Contexte
Projet réalisé dans le cadre du TP « Utiliser GitHub pour gérer et suivre un projet informatique » (EPF, 2e année). Le morpion sert de support : le but est surtout de suivre son développement étape par étape avec Git et GitHub.

Auteur : Bastien NEFUSSY

## Objectifs
Programmer un jeu de morpion complet en Java, en séparant la logique du jeu (Morpion) et le déroulement de la partie (Main).
Implémenter un adversaire informatique, d'abord simple puis imbattable.
Utiliser Git et GitHub avec des commits réguliers et explicites pour conserver l'historique du travail.

## Fonctionnalités
Grille 3x3 affichée dans la console.
Mode 2 joueurs : chaque joueur saisit son nom, puis X et O jouent à tour de rôle.
Mode contre l'ordinateur avec deux niveaux :
Facile : le bot joue au hasard une fois sur deux, il peut donc faire des erreurs et perdre.
Impossible : le bot utilise un algorithme pour ne jamais perdre (au mieux, vous faites match nul).
Vérification des saisies : nombre invalide, case hors grille ou déjà occupée.
Détection de la victoire (lignes, colonnes, diagonales) et du match nul.

## Technologies utilisées
Git/GitHub pour la gestion de versions
VS Code comme environnement de travail