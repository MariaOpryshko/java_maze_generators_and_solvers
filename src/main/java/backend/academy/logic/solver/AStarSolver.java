package backend.academy.logic.solver;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solver.api.PathConstructor;
import backend.academy.logic.solver.api.Solver;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class AStarSolver implements Solver, PathConstructor {

    @Override
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {

        Cell startCell = maze.getCell(start);
        if (startCell.isEmpty() || startCell.type() == Cell.Type.WALL) {
            return List.of();
        }

        Cell endCell = maze.getCell(end);
        if (endCell.isEmpty() || endCell.type() == Cell.Type.WALL) {
            return List.of();
        }
        Map<Coordinate, Integer> hCost = new HashMap<>();
        hCost.put(start, start.distanceTo(end));

        Map<Coordinate, Integer> gCost = new HashMap<>();
        gCost.put(start, 0);

        PriorityQueue<Coordinate> queue = new PriorityQueue<>(
            Comparator.comparingInt(coord -> hCost.get(coord) + gCost.get(coord)));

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
                    hCost.put(coordinate, coordinate.distanceTo(end));
                    queue.add(coordinate);
                }
            }
        }

        return List.of();
    }
}
