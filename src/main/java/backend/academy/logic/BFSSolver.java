package backend.academy.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.interfaces.Solver;

public class BFSSolver implements Solver {
    @Override
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end){

        Cell startCell = maze.getCell(start);
        if (startCell == null || startCell.type() == Cell.Type.WALL) {
            return null;
        }

        Cell endCell = maze.getCell(end);
        if (endCell == null || endCell.type() == Cell.Type.WALL) {
            return null;
        }

        List<Coordinate> path = bfs(maze, start, end);

        return path;
    }

    public List<Coordinate> bfs(Maze maze, Coordinate start, Coordinate end) {
        Queue<Coordinate> queue = new LinkedList<>();
        queue.add(start);

        Map<Coordinate, Coordinate> pathMemory = new HashMap<>();
            
        while(!queue.isEmpty()) {
            Coordinate curCoord = queue.poll();

            if (curCoord.equals(end)) {
                return constructPath (start, end, pathMemory);
            }

            for (Coordinate coordinate : maze.getPassageNeighbors(curCoord)) {
                if (!pathMemory.containsKey(coordinate)) {
                    pathMemory.put(coordinate, curCoord);
                    queue.add(coordinate);
                }
            }
        }
        
        return null;
    }

    public List<Coordinate> constructPath(Coordinate start, Coordinate end, Map<Coordinate, Coordinate>pathMemory) {
        List<Coordinate> path = new ArrayList<>();
        path.add(end);

        Coordinate curCoordinate = path.getLast();
        
        while (!curCoordinate.equals(start)) {
            Coordinate nextCoordinate = pathMemory.get(curCoordinate);

            path.add(nextCoordinate);
            curCoordinate = nextCoordinate;
        }

        return path.reversed();
    }
    
}
