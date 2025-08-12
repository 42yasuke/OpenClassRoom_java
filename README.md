# Pendu – Jeu du Pendu en Java

**Pendu_java** est une implémentation simple du jeu du Pendu, développée en Java. Le programme sélectionne un mot aléatoire depuis une liste et invite l’utilisateur à deviner les lettres une par une.

---

## Fonctionnalités

- Sélection aléatoire d’un mot à deviner à partir de `ListeDeMots.txt`
- Affichage de l’état actuel du mot (lettres devinées ou underscores)
- Gestion des tentatives et des erreurs
- Fin de partie avec message de victoire ou de défaite

---

## Structure du projet

- **`ListeDeMots.txt`** : liste des mots disponibles
- **`RandomLineSelector.java`** : sélectionne une ligne (mot) aléatoire du fichier
- **`Pendu.java`** : logique principale du jeu (affichage, vérification, comptage des vies)
- **`Main.java`** : point d’entrée de l’application (« main »)

---

## Installation & Exécution

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/42yasuke/Pendu_java.git
   cd Pendu_java
   ```
2. Compiler les fichiers Java :
    ```bash
   javac *.java
   ```
3. Exécuter le jeu :
   ```bash
   java Main
   ```
