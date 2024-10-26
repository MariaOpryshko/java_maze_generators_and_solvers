package backend.academy.presentation;

import java.util.List;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.presentation.interfaces.Render;

public class RenderImpl implements Render {
    private static final int FRAME_WIDTH = 1;
    private static final String FRAME_SYM = "\u2588";
    private static final String PATH_SYM = "\u25AB";
    private static final String PATH_ENDS_SYM = "\u25C7";
    private static final String PASSAGE_SYM = " ";
    private static final String WALL_SYM = "\u2593";


    @Override
    public String render(Maze maze){
        StringBuilder mazePicture = new StringBuilder();

        mazePicture.append(FRAME_SYM.repeat(maze.width() + 2 * FRAME_WIDTH))
                   .append(System.lineSeparator());

        for (Cell[] row : maze.grid()) {
            mazePicture.append(FRAME_SYM.repeat(FRAME_WIDTH));
            for (Cell cell : row) {

                if (cell != null) {
                    if (cell.type() == Cell.Type.PASSAGE) {
                        mazePicture.append(PASSAGE_SYM);
                    } else {
                        mazePicture.append(WALL_SYM);
                    }
                } else {
                    mazePicture.append(WALL_SYM);
                }
            }
            mazePicture.append(FRAME_SYM)
                       .append(System.lineSeparator());
        }

        mazePicture.append(FRAME_SYM.repeat(maze.width() + 2 * FRAME_WIDTH))
                   .append(System.lineSeparator());

        return mazePicture.toString();
    }

    @Override
    public String render(Maze maze, List<Coordinate> path){
        StringBuilder mazePicture = new StringBuilder();

        mazePicture.append(FRAME_SYM.repeat(maze.width() + 2 * FRAME_WIDTH))
                   .append(System.lineSeparator());

        // перебираем все ячейки лабиринта
        for (Cell[] row : maze.grid()) {
            mazePicture.append(FRAME_SYM.repeat(FRAME_WIDTH));

            for (Cell cell : row) {
                // заполнена ли ячейка
                if (cell != null) {
                    Coordinate cellCoordinate = new Coordinate(cell.row(), cell.col());

                    // является ли ячейка частью пути
                    if (path.contains(cellCoordinate)) {
                        if (path.getFirst().equals(cellCoordinate) 
                            || path.getLast().equals(cellCoordinate)) {
                            mazePicture.append(PATH_ENDS_SYM);
                        } else {
                            mazePicture.append(PATH_SYM);
                        }
                    
                    } else if (cell.type() == Cell.Type.PASSAGE) {
                        mazePicture.append(PASSAGE_SYM);
                    } else {
                        mazePicture.append(WALL_SYM);
                    }
                    
                } else {
                    mazePicture.append(WALL_SYM);
                }
            }
            mazePicture.append(FRAME_SYM)
                       .append(System.lineSeparator());

        }
        mazePicture.append(FRAME_SYM.repeat(maze.width() + 2 * FRAME_WIDTH))
                   .append(System.lineSeparator());
        return mazePicture.toString();
    }

}
