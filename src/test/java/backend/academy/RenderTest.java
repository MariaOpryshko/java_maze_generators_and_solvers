package backend.academy;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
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

    private static final List<Coordinate> path = List.of(
        new Coordinate(0, 0),
        new Coordinate(0, 1),
        new Coordinate(0, 2),
        new Coordinate(0, 3)
    );


    @Test
    public void renderMazeAndPathCheck() {
        Maze maze = initMazeWithPassageFirstRow();

        RenderImpl render = new RenderImpl();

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
