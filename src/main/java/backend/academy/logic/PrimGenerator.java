package backend.academy.logic;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.interfaces.Generator;
import java.util.ArrayList;

public class PrimGenerator implements Generator {

    @Override
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        ArrayList<Coordinate> waitList = new ArrayList<>();
        waitList.add(new Coordinate(0, 0));

        while (!waitList.isEmpty()) {
            Coordinate curCoordinate = waitList.remove(0);

            if (maze.getCell(curCoordinate).isEmpty()) {

                Cell curCell = new Cell(curCoordinate.row(), curCoordinate.col(), Cell.Type.PASSAGE);
                maze.setCell(curCell);

                ArrayList<Coordinate> newNeighbors = maze.getNewNeighbors(curCoordinate);

                ArrayList<Coordinate> wallList = new ArrayList<>(newNeighbors);
                wallList.retainAll(waitList);

                newNeighbors.removeAll(wallList);

                for (Coordinate wallCoordinate : wallList) {
                    Cell wallCell = new Cell(wallCoordinate.row(), wallCoordinate.col(), Cell.Type.WALL);
                    maze.setCell(wallCell);
                }

                waitList.addAll(newNeighbors);
            }
        }

        return maze;
    }
}
