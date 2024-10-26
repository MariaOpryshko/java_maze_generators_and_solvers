package backend.academy.presentation;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.presentation.interfaces.Render;
import java.util.List;

public class RenderImpl implements Render {
    private static final int FRAME_WIDTH = 1;
    private static final char FRAME_SYM = '\u2588';
    private static final char PATH_SYM = '\u25AB';
    private static final char PATH_ENDS_SYM = '\u25C7';
    private static final char PASSAGE_SYM = ' ';
    private static final char WALL_SYM = '\u2593';

    public String render(Maze maze) {
        StringBuilder mazePicture = new StringBuilder();
        String frameLine = String.valueOf(FRAME_SYM).repeat(maze.width() + 2 * FRAME_WIDTH);

        mazePicture.append(frameLine)
                   .append(System.lineSeparator());

        for (Cell[] row : maze.grid()) {
            mazePicture.append(FRAME_SYM);
            for (Cell cell : row) {
                if (cell.type() == Cell.Type.PASSAGE) {
                    mazePicture.append(PASSAGE_SYM);
                } else {
                    mazePicture.append(WALL_SYM);
                }
            }
            mazePicture.append(FRAME_SYM)
                       .append(System.lineSeparator());
        }

        mazePicture.append(frameLine)
                   .append(System.lineSeparator());

        return mazePicture.toString();
    }

    public String render(Maze maze, List<Coordinate> path) {
        StringBuilder mazePicture = new StringBuilder();
        String frameLine = String.valueOf(FRAME_SYM).repeat(maze.width() + 2 * FRAME_WIDTH);

        mazePicture.append(frameLine)
                   .append(System.lineSeparator());

        // перебираем все ячейки лабиринта
        for (Cell[] row : maze.grid()) {
            mazePicture.append(FRAME_SYM);

            for (Cell cell : row) {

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
            }
            mazePicture.append(FRAME_SYM)
                       .append(System.lineSeparator());

        }
        mazePicture.append(frameLine)
                   .append(System.lineSeparator());
        return mazePicture.toString();
    }

}
