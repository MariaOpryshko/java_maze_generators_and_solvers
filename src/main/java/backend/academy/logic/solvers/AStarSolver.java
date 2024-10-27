package backend.academy.logic.solvers;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solvers.interfaces.PathConstructor;
import backend.academy.logic.solvers.interfaces.Solver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class AStarSolver implements Solver, PathConstructor {

    @Override
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {

        Cell startCell = maze.getCell(start);
        if (startCell.isEmpty() || startCell.type() == Cell.Type.WALL) {
            return null;
        }

        Cell endCell = maze.getCell(end);
        if (endCell.isEmpty() || endCell.type() == Cell.Type.WALL) {
            return null;
        }
        Map<Coordinate, Integer> hCost = new HashMap<>();
        hCost.put(start, distance(start, end));

        Map<Coordinate, Integer> gCost = new HashMap<>();
        gCost.put(start, 0);

        PriorityQueue<Coordinate> queue = new PriorityQueue<>(
            (coord1, coord2) -> Integer.compare(hCost.get(coord1) + gCost.get(coord1),
                                                hCost.get(coord2) + gCost.get(coord2)));

        queue.add(start);

        Map<Coordinate, Coordinate> pathMemory = new HashMap<>();

        while (!queue.isEmpty()) {
            Coordinate curCoord = queue.poll();

            if (curCoord.equals(end)) {
                return constructPath(start, end, pathMemory);
            }

            for (Coordinate coordinate : maze.getPassageNeighbors(curCoord)) {
                if (!pathMemory.containsKey(coordinate)) {
                    pathMemory.put(coordinate, curCoord);
                    gCost.put(coordinate, gCost.get(curCoord) + 1);
                    hCost.put(coordinate, distance(coordinate, end));
                    queue.add(coordinate);
                }
            }
        }

        return null;
    }

    private static int distance(Coordinate a, Coordinate b) {
        return Math.abs(a.row() - b.row()) + Math.abs(a.col() - b.col());
    }

}
