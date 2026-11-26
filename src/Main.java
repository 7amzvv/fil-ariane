import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import model.*;
import solver.*;
import view.MazePanel;

public final class Main extends JPanel {
    private final MazeGenerator generator = new MazeGenerator();
    private Grid grid = generator.generate(13, 21);
    private final MazePanel board = new MazePanel(grid);
    private final JComboBox<String> choice = new JComboBox<>(new String[]{"BFS", "DFS", "Dijkstra"});
    private final JLabel info = new JLabel();
    private final Timer timer = new Timer(35, event -> advance());
    private SearchResult result;
    private int index;

    public Main() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton start = new JButton("Résoudre");
        JButton generate = new JButton("Nouveau labyrinthe");
        bar.add(new JLabel("Algorithme"));
        bar.add(choice);
        bar.add(start);
        bar.add(generate);
        add(bar, BorderLayout.NORTH);
        add(board, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        start.addActionListener(event -> solve());
        generate.addActionListener(event -> {
            grid = generator.generate(13, 21);
            board.setGrid(grid);
            reset();
        });
        choice.addActionListener(event -> reset());
        reset();
    }

    private void reset() {
        timer.stop();
        board.clearResult();
        index = 0;
        info.setText("D = départ     A = arrivée     Bleu = cases explorées     Jaune = chemin");
    }

    private void solve() {
        reset();
        MazeSolver solver = switch (choice.getSelectedIndex()) {
            case 0 -> new BFSSolver();
            case 1 -> new DFSSolver();
            default -> new DijkstraSolver();
        };
        result = solver.solve(grid);
        info.setText("Recherche en cours…");
        timer.start();
    }

    private void advance() {
        if (index < result.visitedCount()) {
            board.showExplored(result.explored().get(index));
            index++;
            return;
        }
        timer.stop();
        board.showPath(result.path());
        info.setText(result.found()
            ? "Chemin trouvé en " + result.pathLength() + " pas. Cases explorées : " + index
            : "Aucun chemin.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Labyrinthe");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new Main());
            frame.setSize(740, 530);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}