# Labyrinthe en Java

**Projet de L2 · FADLI Hamza · 14 jours de réalisation**

Comment deux algorithmes peuvent-ils trouver le même chemin en explorant un nombre différent de cases ? Cette application permet de le voir sur un labyrinthe de 13 lignes et 21 colonnes. On choisit BFS, DFS ou Dijkstra, puis on regarde les cases explorées apparaître en bleu. À la fin, le trajet du départ **D** à l’arrivée **A** apparaît en jaune.

## Lancer le projet

Sous Windows, avec un **JDK 17 ou plus récent**, télécharger le dépôt depuis **Code → Download ZIP**, extraire le dossier et double-cliquer sur **run.bat**. Le script compile les sources puis ouvre la fenêtre. Java Swing est inclus dans le JDK.

Avec Java 17 ou plus récent, on peut aussi lancer directement la version compilée depuis le dossier du projet :

```sh
java -jar Labyrinthe.jar
```

## Une comparaison à essayer

1. Choisir **BFS**, cliquer sur **Résoudre** et relever le nombre de pas et de cases explorées sous la grille.
2. Choisir **DFS** et relancer **Résoudre** sur la même grille. Observer ce qui se passe quand le parcours s’engage dans une impasse.
3. Essayer **Dijkstra**, puis cliquer sur **Nouveau labyrinthe** pour refaire l’expérience avec d’autres couloirs.

Voici un résultat reproductible avec la graine 0 du programme de test :

| Algorithme | Structure utilisée | Longueur du chemin | Cases explorées |
|---|---|---:|---:|
| BFS | File | 96 pas | 124 |
| DFS | Pile | 96 pas | 111 |
| Dijkstra | File de priorité | 96 pas | 124 |

Le générateur creuse un **labyrinthe parfait** : il existe un seul chemin simple entre deux cases accessibles. Les trois méthodes retrouvent donc le même trajet. DFS suit une branche jusqu’au bout et le nombre de cases qu’il visite dépend des embranchements. Sur cet exemple, il atteint l’arrivée plus tôt. Le résultat peut changer avec un autre labyrinthe.

Chaque déplacement coûte un point. BFS examine les cases par nombre de pas croissant. Dijkstra les traite par coût croissant et, à coût égal, dans leur ordre d’insertion. Cela explique les chiffres identiques de BFS et Dijkstra ici.

## Compétences mises en pratique

- **Modélisation objet.** Une case connaît sa position et son parent. La grille se charge des murs et des voisins accessibles.
- **Algorithmique des graphes.** Chaque case accessible est un sommet, et un déplacement horizontal ou vertical relie deux sommets voisins.
- **Polymorphisme.** Les trois solveurs implémentent la même interface. Le bouton Résoudre peut donc lancer chacun de la même façon.
- **Programmation événementielle.** Les boutons déclenchent les actions et un minuteur Swing affiche la progression case par case.
- **Tests reproductibles.** Une graine fixe permet de recréer la même carte pour vérifier un résultat.

## Difficultés et solutions

**Creuser des impasses tout en gardant une sortie accessible.** Le générateur choisit une salle voisine encore inexplorée et ouvre le mur qui les sépare. Quand il arrive dans une impasse, il remonte sa pile jusqu’à une salle qui possède encore un voisin à visiter.

**Retrouver le trajet après l’exploration.** La liste des cases bleues contient aussi les détours. Chaque solveur conserve le parent de chaque case du trajet. À l’arrivée, il suffit de remonter ces parents puis de lire le chemin dans le sens départ–arrivée.

**Relancer un parcours sur la même carte.** Les marques de visite et les parents du premier essai pourraient fausser le suivant. Avant chaque recherche, le solveur réinitialise ces données. L’interface arrête aussi le minuteur précédent et nettoie les couleurs.

## Se repérer dans le code

| Emplacement | Rôle |
|---|---|
| `src/Main.java` | Fenêtre, boutons et déroulement de l’animation |
| `src/model/` | Cases, grille, voisins et génération du labyrinthe |
| `src/solver/` | BFS, DFS, Dijkstra et reconstruction du chemin |
| `src/view/MazePanel.java` | Dessin du labyrinthe et couleurs des cases |
| `test/Verification.java` | Vérification des solutions sur 20 labyrinthes et sur une grille bloquée |

Pour rejouer les tests depuis la racine du dépôt avec un JDK 17 ou plus récent :

```sh
javac --release 17 -encoding UTF-8 -sourcepath src -d bin test/Verification.java
java -cp bin Verification
```

Le programme affiche les mesures du tableau, vérifie que chaque pas relie deux cases voisines et termine par `Tests OK`.

## Recherches et sources

1. Pour comprendre pourquoi une file permet à BFS de visiter les sommets par distance croissante et comment DFS suit les branches d’un graphe. [Robert Sedgewick et Kevin Wayne — Undirected Graphs, support de cours PDF](https://algs4.cs.princeton.edu/lectures/keynote/41UndirectedGraphs.pdf)
2. Pour comprendre comment Dijkstra choisit la prochaine case à examiner et met à jour la meilleure distance connue. [Robert Sedgewick et Kevin Wayne — Shortest Paths, chapitre 4.4](https://algs4.cs.princeton.edu/44sp/)

**Crédit : FADLI Hamza**