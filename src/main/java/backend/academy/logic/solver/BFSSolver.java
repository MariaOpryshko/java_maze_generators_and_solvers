package backend.academy.logic.solver;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solver.api.PathConstructor;
import backend.academy.logic.solver.api.Solver;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class BFSSolver implements Solver, PathConstructor {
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

        List<Coordinate> path = bfs(maze, start, end);

        return path;
    }

    private List<Coordinate> bfs(Maze maze, Coordinate start, Coordinate end) {
        Queue<Coordinate> queue = new LinkedList<>();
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
                    queue.add(coordinate);
                }
            }
        }

        return List.of();
    }
}
