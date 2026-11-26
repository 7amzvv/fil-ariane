package solver;

import java.util.*;
import model.*;

public final class DijkstraSolver extends AbstractSolver {
    private record Entry(Cell cell, int distance, int order) {}
    public SearchResult solve(Grid grid) {
        grid.resetSearch();
        long start = System.nanoTime();
        var queue = new PriorityQueue<>(Comparator.comparingInt(Entry::distance).thenComparingInt(Entry::order));
        var distance = new HashMap<Cell, Integer>();
        var explored = new ArrayList<Cell>();
        int order = 0;
        queue.add(new Entry(grid.getStart(), 0, order++));
        distance.put(grid.getStart(), 0);
        while (!queue.isEmpty()) {
            Entry entry = queue.remove();
            Cell cell = entry.cell();
            if (cell.isVisited()) continue;
            cell.setVisited(true);
            explored.add(cell);
            if (cell == grid.getEnd()) {
                return new SearchResult(explored, reconstructPath(grid.getStart(), cell), System.nanoTime() - start);
            }
            for (Cell next : grid.getNeighbors(cell)) {
                int total = entry.distance() + 1;
                if (total < distance.getOrDefault(next, Integer.MAX_VALUE)) {
                    distance.put(next, total);
                    next.setParent(cell);
                    queue.add(new Entry(next, total, order++));
                }
            }
        }
        return new SearchResult(explored, List.of(), System.nanoTime() - start);
    }
}