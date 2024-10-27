package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.Test;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solvers.BFSSolver;
import backend.academy.presentation.RenderImpl;

public class RenderCheck {
    private static final int FRAME_WIDTH = 1;
    private static final char FRAME_SYM = '\u2588';
    private static final char PATH_SYM = '\u25AB';
    private static final char PATH_ENDS_SYM = '\u25C7';
    private static final char PASSAGE_SYM = ' ';
    private static final char WALL_SYM = '\u2593';

    @Test
    public void renderMazeCheck() {
        RenderImpl render = new RenderImpl();
        Maze maze = new Maze(5, 5);
        StringBuilder expectedPicture = new StringBuilder();

        String frameLine = String.valueOf(FRAME_SYM).repeat(maze.width() + 2 * FRAME_WIDTH);

        expectedPicture.append(frameLine)
                       .append(System.lineSeparator())
                       .append(FRAME_SYM);

        for (int j = 0; j < 5; j++) {
            expectedPicture.append(PASSAGE_SYM);
            Cell passageCell = new Cell(0, j, Cell.Type.PASSAGE);
            maze.setCell(passageCell);
        }

        expectedPicture.append(FRAME_SYM)
                       .append(System.lineSeparator());

        for (int i = 1; i < 5; i++) {
            expectedPicture.append(FRAME_SYM);

            for (int j = 0; j < 5; j++) {
                expectedPicture.append(WALL_SYM);
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }

            expectedPicture.append(FRAME_SYM)
                           .append(System.lineSeparator());
        } 
        expectedPicture.append(frameLine)
                       .append(System.lineSeparator());

        String realPic = render.render(maze);

        assertEquals(expectedPicture.toString(), realPic);
    }

    @Test
    public void renderMazeAndPathCheck() {
        BFSSolver solver = new BFSSolver();
        RenderImpl render = new RenderImpl();

        Coordinate start = new Coordinate(0, 0);
        Coordinate end = new Coordinate(0, 2);

        Maze maze = new Maze(5, 5);

        
        StringBuilder expectedPicture = new StringBuilder();
        
        String frameLine = String.valueOf(FRAME_SYM).repeat(maze.width() + 2 * FRAME_WIDTH);
        
        expectedPicture.append(frameLine)
        .append(System.lineSeparator())
        .append(FRAME_SYM)
        .append(PATH_ENDS_SYM)
        .append(PATH_SYM)
        .append(PATH_ENDS_SYM)
        .append(PASSAGE_SYM)
        .append(PASSAGE_SYM)
        .append(FRAME_SYM)
        .append(System.lineSeparator());
        
        for (int j = 0; j < 5; j++) {
            Cell passageCell = new Cell(0, j, Cell.Type.PASSAGE);
            maze.setCell(passageCell);
        }
        
        for (int i = 1; i < 5; i++) {
            expectedPicture.append(FRAME_SYM);
            
            for (int j = 0; j < 5; j++) {
                expectedPicture.append(WALL_SYM);
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
            
            expectedPicture.append(FRAME_SYM)
            .append(System.lineSeparator());
        } 
        expectedPicture.append(frameLine)
        .append(System.lineSeparator());
        
        List<Coordinate> path = solver.solve(maze, start, end);
        String realPic = render.render(maze, path);

        assertEquals(expectedPicture.toString(), realPic);
    }
}
