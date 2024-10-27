package backend.academy.logic.generators;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generators.intefaces.Generator;

import java.util.ArrayList;
import java.util.Collections;

public class PrimGenerator implements Generator {

    @Override
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        ArrayList<Coordinate> waitList = new ArrayList<>();
        waitList.add(new Coordinate(0, 0));

        while (!waitList.isEmpty()) {
            Coordinate curCoordinate = waitList.remove(0);
            Collections.shuffle(waitList);

            if (maze.getCell(curCoordinate).isEmpty()) {

                Cell curCell = new Cell(curCoordinate.row(), curCoordinate.col(), Cell.Type.PASSAGE);
                maze.setCell(curCell);

                ArrayList<Coordinate> newNeighbors = maze.getUnsetNeighbors(curCoordinate);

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

    // private Coordinate pickRand(ArrayList<Coordinate> cells) {
    //     Random random = new Random();

    //     int randIndex = random.nextInt(cells.size());

    //     return cells.get(randIndex);
    // }
}
