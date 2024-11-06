package backend.academy;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solver.BFSSolver;
import backend.academy.presentation.RenderImpl;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RenderTest {
    private static final String expectedPic =
        """
            ███████
            █◇▫▫◇ █
            █▓▓▓▓▓█
            █▓▓▓▓▓█
            █▓▓▓▓▓█
            █▓▓▓▓▓█
            ███████
            """;

    private static final Coordinate start = new Coordinate(0, 0);
    private static final Coordinate end = new Coordinate(0, 3);

    @Test
    public void renderMazeAndPathCheck() {
        Maze maze = initMazeWithPassageFirstRow();

        BFSSolver solver = new BFSSolver();
        RenderImpl render = new RenderImpl();

        List<Coordinate> path = solver.solve(maze, start, end);

        String realPic = render.render(maze, path);

        assertEquals(expectedPic, realPic);
    }

    private Maze initMazeWithPassageFirstRow() {
        Maze maze = new Maze(5, 5);

        for (int j = 0; j < 5; j++) {
            Cell passageCell = new Cell(0, j, Cell.Type.PASSAGE);
            maze.setCell(passageCell);
        }

        for (int i = 1; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }

        }

        return maze;
    }
}
