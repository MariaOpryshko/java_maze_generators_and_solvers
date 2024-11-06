package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;

public class MazeTest {
    private final Maze mazeWithPassageRow;
    private final Maze mazeWithNoPassages;
    private final List<Coordinate> firstRow;

    private static final int MAZE_WIDTH = 5;
    private static final int MAZE_HEIGHT = 5;

    public MazeTest() {
        this.mazeWithPassageRow = initMazeWithPassageRow();
        this.mazeWithNoPassages = initMazeWithNoPassages();
        this.firstRow = firstRowCoordinates();
    }

    @Test
    public void getAllPassages_FirstRowIsPassage() {
        List<Coordinate> passageCoordinates = mazeWithPassageRow.getAllPassages();

        assertEquals(firstRow.size(), passageCoordinates.size());
        assertTrue(passageCoordinates.containsAll(firstRow));
    }

    @Test
    public void getAllPassages_NoPassages() {

        List<Coordinate> passageCoordinates = mazeWithNoPassages.getAllPassages();

        assertEquals(0, passageCoordinates.size());
        assertTrue(passageCoordinates.isEmpty());
    }

    @Test
    public void getNeighbors_CornerCell() {
        Maze maze = new Maze(MAZE_HEIGHT, MAZE_WIDTH);

        Cell cornerCell = new Cell(0, 0, null);
        Cell right = maze.getCell(new Coordinate(0, 1));
        Cell down = maze.getCell(new Coordinate(1, 0));

        List<Cell> expectedNeighbors = new ArrayList<>();
        expectedNeighbors.add(right);
        expectedNeighbors.add(down);


        List<Cell> neighbors = maze.getNeighbors(cornerCell);

        assertEquals(expectedNeighbors.size(), neighbors.size());
        assertTrue(neighbors.containsAll(expectedNeighbors));
    }

    @Test
    public void getNeighbors_MiddleCell() {
        Maze maze = new Maze(MAZE_HEIGHT, MAZE_WIDTH);

        Cell cell = new Cell(1, 1, null);

        Cell up = maze.getCell(new Coordinate(0, 1));
        Cell left = maze.getCell(new Coordinate(1, 0));
        Cell down = maze.getCell(new Coordinate(2, 1));
        Cell right = maze.getCell(new Coordinate(1, 2));

        ArrayList<Cell> expectedNeighbors = new ArrayList<>();
        expectedNeighbors.add(up);
        expectedNeighbors.add(left);
        expectedNeighbors.add(down);
        expectedNeighbors.add(right);

        List<Cell> neighbors = maze.getNeighbors(cell);

        assertEquals(expectedNeighbors.size(), neighbors.size());
        assertTrue(neighbors.containsAll(expectedNeighbors));
    }

    @Test
    public void getPassageNeighbors_NoPassageNeighbors() {
        Maze maze = mazeWithNoPassages;

        Cell cell = new Cell(0, 0, null);

        List<Coordinate> passageNeighborsCoordinates = maze.getPassageNeighbors(cell.toCoordinate());
        List<Cell> passageNeighborsCells = maze.getPassageNeighbors(cell);


        assertEquals(passageNeighborsCoordinates.size(), 0);
        assertTrue(passageNeighborsCoordinates.isEmpty());

        assertEquals(passageNeighborsCells.size(), 0);
        assertTrue(passageNeighborsCells.isEmpty());
    }

    @Test
    public void getPassageNeighbors_TwoPassageNeighbors() {
        Maze maze = mazeWithPassageRow;

        Cell cell = maze.getCell(new Coordinate(0, 1));
        Cell leftPassage = maze.getCell(new Coordinate(0, 0));
        Cell rightPassage = maze.getCell(new Coordinate(0, 2));

        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();
        expectedCoordinates.add(leftPassage.toCoordinate());
        expectedCoordinates.add(rightPassage.toCoordinate());

        ArrayList<Cell> expectedCells = new ArrayList<>();
        expectedCells.add(leftPassage);
        expectedCells.add(rightPassage);


        List<Coordinate> passageNeighborsCoordinates = maze.getPassageNeighbors(cell.toCoordinate());
        List<Cell> passageNeighborsCells = maze.getPassageNeighbors(cell);


        assertEquals(passageNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(passageNeighborsCoordinates));

        assertEquals(passageNeighborsCells.size(), expectedCells.size());
        assertTrue(expectedCells.containsAll(passageNeighborsCells));
    }

    @Test
    public void getUnsetNeighbors_NoUnsetNeighbors() {
        List<Coordinate> expectedCoordinates = List.of();

        Coordinate coordinate = new Coordinate(1, 1);

        List<Coordinate> unsetNeighborsCoordinates = mazeWithNoPassages.getUnsetNeighbors(coordinate);

        assertEquals(unsetNeighborsCoordinates.size(), 0);
        assertTrue(unsetNeighborsCoordinates.isEmpty());
    }

    @Test
    public void getUnsetNeighbors_TwoUnsetNeighbors() {
        Maze maze = initMazeWithUnsetFirstRow();

        Cell cell = maze.getCell(new Coordinate(0, 1));
        Cell leftPassage = maze.getCell(new Coordinate(0, 0));
        Cell rightPassage = maze.getCell(new Coordinate(0, 2));

        List<Coordinate> expectedCoordinates = new ArrayList<>();
        expectedCoordinates.add(leftPassage.toCoordinate());
        expectedCoordinates.add(rightPassage.toCoordinate());

        List<Coordinate> passageNeighborsCoordinates = maze.getUnsetNeighbors(cell.toCoordinate());

        assertEquals(passageNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(passageNeighborsCoordinates));
    }

    private Maze initMazeWithPassageRow() {
        Maze maze = new Maze(MAZE_HEIGHT, MAZE_WIDTH);

        for (int j = 0; j < MAZE_WIDTH; j++) {
            Cell passageCell = new Cell(0, j, Cell.Type.PASSAGE);
            maze.setCell(passageCell);
        }

        for (int i = 1; i < MAZE_HEIGHT; i++) {
            for (int j = 0; j < MAZE_WIDTH; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        return maze;
    }

    private Maze initMazeWithNoPassages() {
        Maze maze = new Maze(MAZE_HEIGHT, MAZE_WIDTH);

        for (int i = 0; i < MAZE_HEIGHT; i++) {
            for (int j = 0; j < MAZE_WIDTH; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        return maze;
    }

    private List<Coordinate> firstRowCoordinates() {
        List<Coordinate> firstRow = new ArrayList<>(MAZE_WIDTH);

        for (int j = 0; j < 5; j++) {
            Coordinate coord = new Coordinate(0, j);
            firstRow.add(coord);
        }

        return firstRow;
    }

    private Maze initMazeWithUnsetFirstRow() {
        Maze maze = new Maze(5, 5);

        for (int i = 1; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        return maze;
    }


}
