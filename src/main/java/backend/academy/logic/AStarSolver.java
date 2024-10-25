package backend.academy.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.interfaces.Solver;

public class AStarSolver implements Solver {
    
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
        
        Map<Coordinate, Integer> hCost = initHCost(maze, end);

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
                return constructPath (start, end, pathMemory);
            }

            for (Coordinate coordinate : maze.getPassageNeighbors(curCoord)) {
                if (!pathMemory.containsKey(coordinate)) {
                    pathMemory.put(coordinate, curCoord);
                    gCost.put(coordinate, gCost.get(curCoord) + 1);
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

    private static int distance(Coordinate a, Coordinate b) {
        return Math.abs(a.row() - b.row()) + Math.abs(a.col() - b.col());
    }

    public Map<Coordinate, Integer> initHCost(Maze maze, Coordinate end) {
        Map<Coordinate, Integer> hCost = new HashMap<>();

        ArrayList<Coordinate> passagesList = maze.getAllPassages();

        for (Coordinate passage : passagesList) {
            int h = distance(passage, end);
            hCost.put(passage, h);
        }

        return hCost; 
    }
}
