package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import org.junit.jupiter.api.Test;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.solver.AStarSolver;
import backend.academy.logic.solver.BFSSolver;
import backend.academy.logic.solver.api.Solver;

public class SolversTest {
     /* 
    ███████
    █◇▫▓▓◇█
    █▓▫▓ ▫█
    █▫▫ ▓▫█
    █▫▓▓▫▫█
    █▫▫▫▫▓█
    ███████
     */
    private static final Maze maze = initMaze();
    private static final Coordinate start = maze.getCell(new Coordinate(0, 0)).toCoordinate();
    private static final Coordinate end = maze.getCell(new Coordinate(0, 4)).toCoordinate();
    private static final List<Coordinate> correctPath = initPath();

    @Test
    public void AStarSolverTest() {
        Solver solver = new AStarSolver();

        List<Coordinate> path = solver.solve(maze, start, end);

        assertEquals(path.size(), correctPath.size());
        assertTrue(correctPath.containsAll(path));
    }

    @Test
    public void BFSSolverTest() {
        Solver solver = new BFSSolver();

        List<Coordinate> path = solver.solve(maze, start, end);

        assertEquals(path.size(), correctPath.size());
        assertTrue(correctPath.containsAll(path));
    }

    /* 
    ███████
    █  ▓▓ █
    █▓ ▓  █
    █   ▓ █
    █ ▓▓  █
    █    ▓█
    ███████
     */
    private static Maze initMaze() {
        Maze maze = new Maze(5, 5);

        //строка 0
        maze.setCell(new Cell(0, 0, Cell.Type.PASSAGE));
        maze.setCell(new Cell(0, 1, Cell.Type.PASSAGE));
        maze.setCell(new Cell(0, 2, Cell.Type.WALL));
        maze.setCell(new Cell(0, 3, Cell.Type.WALL));
        maze.setCell(new Cell(0, 4, Cell.Type.PASSAGE));

        //строка 1
        maze.setCell(new Cell(1, 0, Cell.Type.WALL));
        maze.setCell(new Cell(1, 1, Cell.Type.PASSAGE));
        maze.setCell(new Cell(1, 2, Cell.Type.WALL));
        maze.setCell(new Cell(1, 3, Cell.Type.PASSAGE));
        maze.setCell(new Cell(1, 4, Cell.Type.PASSAGE));

        //строка 2
        maze.setCell(new Cell(2, 0, Cell.Type.PASSAGE));
        maze.setCell(new Cell(2, 1, Cell.Type.PASSAGE));
        maze.setCell(new Cell(2, 2, Cell.Type.PASSAGE));
        maze.setCell(new Cell(2, 3, Cell.Type.WALL));
        maze.setCell(new Cell(2, 4, Cell.Type.PASSAGE));

        //строка 3
        maze.setCell(new Cell(3, 0, Cell.Type.PASSAGE));
        maze.setCell(new Cell(3, 1, Cell.Type.WALL));
        maze.setCell(new Cell(3, 2, Cell.Type.WALL));
        maze.setCell(new Cell(3, 3, Cell.Type.PASSAGE));
        maze.setCell(new Cell(3, 4, Cell.Type.PASSAGE));

        //строка 4
        maze.setCell(new Cell(4, 0, Cell.Type.PASSAGE));
        maze.setCell(new Cell(4, 1, Cell.Type.PASSAGE));
        maze.setCell(new Cell(4, 2, Cell.Type.PASSAGE));
        maze.setCell(new Cell(4, 3, Cell.Type.PASSAGE));
        maze.setCell(new Cell(4, 4, Cell.Type.WALL));


        return maze;
    }

    /* 
    ███████
    █◇▫▓▓◇█
    █▓▫▓ ▫█
    █▫▫ ▓▫█
    █▫▓▓▫▫█
    █▫▫▫▫▓█
    ███████
     */
    private static List<Coordinate> initPath() {
        return List.of(
            new Coordinate(0, 0),
            new Coordinate(0, 1),
            new Coordinate(1, 1),
            new Coordinate(2, 1),
            new Coordinate(2, 0),
            new Coordinate(3, 0),
            new Coordinate(4, 0),
            new Coordinate(4, 1),
            new Coordinate(4, 2),
            new Coordinate(4, 3),
            new Coordinate(3, 3),
            new Coordinate(3, 4),
            new Coordinate(2, 4),
            new Coordinate(1, 4),
            new Coordinate(0, 4)
        );
    }

}
