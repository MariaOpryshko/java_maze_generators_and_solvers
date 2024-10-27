package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;

public class MazeTest {
    @Test
    public void getAllPassages_FirstRowIsPassage() {
        Maze maze = new Maze(5, 5);
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>(5);

        for (int j = 0; j < 5; j++) {
            expectedCoordinates.add(new Coordinate(0, j));

            Cell passageCell = new Cell(0, j, Cell.Type.PASSAGE);
            maze.setCell(passageCell);
        }

        for (int i = 1; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        ArrayList<Coordinate> passageCoordinates = maze.getAllPassages();

        assertEquals(expectedCoordinates.size(), passageCoordinates.size());
        assertTrue(passageCoordinates.containsAll(expectedCoordinates));
    }

    @Test
    public void getAllPassages_NoPassages() {
        Maze maze = new Maze(5, 5);
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        ArrayList<Coordinate> passageCoordinates = maze.getAllPassages();

        assertEquals(expectedCoordinates.size(), passageCoordinates.size());
        assertTrue(passageCoordinates.containsAll(expectedCoordinates));
    }

    @Test
    public void getNeighbors_CornerCell() {
        Maze maze = new Maze(5, 5);

        Cell cornerCell = new Cell(0, 0, null);
        Cell right = maze.getCell(new Coordinate(0, 1));
        Cell down = maze.getCell(new Coordinate(1, 0));

        ArrayList<Cell> expectedNeighbors = new ArrayList<>();
        expectedNeighbors.add(right);
        expectedNeighbors.add(down);


        ArrayList<Cell> neighbors = maze.getNeighbors(cornerCell);

        assertEquals(expectedNeighbors.size(), neighbors.size());
        assertTrue(neighbors.containsAll(expectedNeighbors));
    }

    @Test
    public void getNeighbors_MiddleCell() {
        Maze maze = new Maze(5, 5);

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

        ArrayList<Cell> neighbors = maze.getNeighbors(cell);

        assertEquals(expectedNeighbors.size(), neighbors.size());
        assertTrue(neighbors.containsAll(expectedNeighbors));
    }

    @Test
    public void getPassageNeighbors_NoPassageNeighbors() {
        Maze maze = new Maze(5, 5);
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();
        ArrayList<Cell> expectedCells = new ArrayList<>();

        Cell cell = new Cell(0, 0, null);

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        ArrayList<Coordinate> passageNeighborsCoordinates = maze.getPassageNeighbors(cell.toCoordinate());
        ArrayList<Cell> passageNeighborsCells = maze.getPassageNeighbors(cell);


        assertEquals(passageNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(passageNeighborsCoordinates));

        assertEquals(passageNeighborsCells.size(), expectedCells.size());
        assertTrue(expectedCells.containsAll(passageNeighborsCells));
    }

    @Test
    public void getPassageNeighbors_TwoPassageNeighbors() {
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
        
        Cell cell = maze.getCell(new Coordinate(0, 1));
        Cell leftPassage = maze.getCell(new Coordinate(0, 0));
        Cell rightPassage = maze.getCell(new Coordinate(0, 2));
        
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();
        expectedCoordinates.add(leftPassage.toCoordinate());
        expectedCoordinates.add(rightPassage.toCoordinate());

        ArrayList<Cell> expectedCells = new ArrayList<>();
        expectedCells.add(leftPassage);
        expectedCells.add(rightPassage);


        ArrayList<Coordinate> passageNeighborsCoordinates = maze.getPassageNeighbors(cell.toCoordinate());
        ArrayList<Cell> passageNeighborsCells = maze.getPassageNeighbors(cell);


        assertEquals(passageNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(passageNeighborsCoordinates));

        assertEquals(passageNeighborsCells.size(), expectedCells.size());
        assertTrue(expectedCells.containsAll(passageNeighborsCells));
    }

    @Test
    public void getUnsetNeighbors_NoUnsetNeighbors() {
        Maze maze = new Maze(5, 5);
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();

        Cell cell = new Cell(0, 0, null);

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.WALL);
                maze.setCell(wallCell);
            }
        }

        ArrayList<Coordinate> unsetNeighborsCoordinates = maze.getUnsetNeighbors(cell.toCoordinate());
        
        assertEquals(unsetNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(unsetNeighborsCoordinates));
    }
    
    @Test
    public void getUnsetNeighbors_TwoPassageNeighbors() {
        Maze maze = new Maze(5, 5);
                
        for (int i = 1; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Cell wallCell = new Cell(i, j, Cell.Type.PASSAGE);
                maze.setCell(wallCell);
            }
        }
        
        Cell cell = maze.getCell(new Coordinate(0, 1));
        Cell leftPassage = maze.getCell(new Coordinate(0, 0));
        Cell rightPassage = maze.getCell(new Coordinate(0, 2));
        
        ArrayList<Coordinate> expectedCoordinates = new ArrayList<>();
        expectedCoordinates.add(leftPassage.toCoordinate());
        expectedCoordinates.add(rightPassage.toCoordinate());

        ArrayList<Coordinate> passageNeighborsCoordinates = maze.getUnsetNeighbors(cell.toCoordinate());

        assertEquals(passageNeighborsCoordinates.size(), expectedCoordinates.size());
        assertTrue(expectedCoordinates.containsAll(passageNeighborsCoordinates));
    }

}
