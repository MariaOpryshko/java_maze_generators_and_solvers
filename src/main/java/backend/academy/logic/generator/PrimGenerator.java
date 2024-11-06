package backend.academy.logic.generator;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generator.api.Generator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PrimGenerator implements Generator {
    @Override
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        List<Coordinate> waitList = new ArrayList<>();
        waitList.add(new Coordinate(0, 0));

        while (!waitList.isEmpty()) {
            Coordinate curCoordinate = waitList.removeFirst();
            Collections.shuffle(waitList);

            if (maze.getCell(curCoordinate).isEmpty()) {

                Cell curCell = new Cell(curCoordinate.row(), curCoordinate.col(), Cell.Type.PASSAGE);
                maze.setCell(curCell);


                List<Coordinate> wallList = maze.getUnsetNeighbors(curCoordinate);
                wallList.retainAll(waitList);

                List<Coordinate> newNeighbors = maze.getUnsetNeighbors(curCoordinate);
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
