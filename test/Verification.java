import java.util.List;
import java.util.Random;
import model.*;
import solver.*;

public class Verification {
    private static void verifier(boolean condition) {
        if (!condition) throw new AssertionError("Résultat inattendu");
    }

    public static void main(String[] args) {
        List<MazeSolver> solveurs = List.of(new BFSSolver(), new DFSSolver(), new DijkstraSolver());
        for (int graine = 0; graine < 20; graine++) {
            Grid grille = new MazeGenerator(new Random(graine)).generate(13, 21);
            List<Cell> attendu = new BFSSolver().solve(grille).path();
            for (MazeSolver solveur : solveurs) {
                SearchResult resultat = solveur.solve(grille);
                List<Cell> chemin = resultat.path();
                verifier(resultat.found() && chemin.equals(attendu));
                verifier(chemin.get(0) == grille.getStart());
                verifier(chemin.get(chemin.size() - 1) == grille.getEnd());
                for (int i = 1; i < chemin.size(); i++) {
                    verifier(grille.getNeighbors(chemin.get(i - 1)).contains(chemin.get(i)));
                }
                if (graine == 0) System.out.printf("%s : %d pas, %d cases%n",
                    solveur.getClass().getSimpleName(), resultat.pathLength(), resultat.visitedCount());
            }
        }
        Grid bloquee = new Grid(1, 3);
        bloquee.setWall(0, 1, true);
        for (MazeSolver solveur : solveurs) verifier(!solveur.solve(bloquee).found());
        System.out.println("Tests OK");
    }
}