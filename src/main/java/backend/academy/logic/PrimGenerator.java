package backend.academy.logic;

import java.util.ArrayList;
import java.util.Random;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.interfaces.Generator;
import backend.academy.presentation.RenderImpl;

public class PrimGenerator implements Generator {
    private int height;
    private int width;
    private Cell[][] grid;

    // private ArrayList<Cell> visited = new ArrayList<>();
    private static ArrayList<Coordinate> waitList = new ArrayList<>();

    @Override
    public Maze generate(int height, int width){
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];
        
        Cell startCell = new Cell(0, 0, Cell.Type.PASSAGE);
        setCell(startCell);
        // grid[0][0] = startCell;

        waitList.addAll(getNewNeighbors(startCell));

        while (!waitList.isEmpty()) {
            Coordinate next = getRandFromWaitList();

            if (grid[next.row()][next.col()] == null) {

                Cell newCell = new Cell(next.row(), next.col(), Cell.Type.PASSAGE);
                setCell(newCell);
                // grid[newCell.row()][newCell.col()] = newCell;


                ArrayList<Coordinate> newNeighbors = getNewNeighbors(newCell);
                
                ArrayList<Coordinate> wallList = new ArrayList<>(newNeighbors);
                wallList.retainAll(waitList);

                for (Coordinate coordinate : wallList) {
                    Cell wallCell = new Cell(coordinate.row(), coordinate.col(), Cell.Type.WALL);
                    setCell(wallCell);
                    // grid[wallCell.row()][wallCell.col()] = wallCell;
                }

                waitList.addAll(newNeighbors);
            }
        }

        Maze ans = new Maze(height, width, grid);
        return ans;
    }

    public ArrayList<Coordinate> getNewNeighbors(Cell cell) {
        ArrayList<Coordinate> neighbors = new ArrayList<>();

        if (cell.row() > 0 && grid[cell.row() - 1][cell.col()] == null) {
            Coordinate up = new Coordinate(cell.row() - 1, cell.col());
            neighbors.add(up);
        }

        if(cell.row() < height - 1 && grid[cell.row() + 1][cell.col()] == null) {
            Coordinate down = new Coordinate(cell.row() + 1, cell.col());
            neighbors.add(down);
        }

        if(cell.col() > 0 && grid[cell.row()][cell.col() - 1] == null) {
            Coordinate left = new Coordinate(cell.row(), cell.col() - 1);
            neighbors.add(left);
        }

        if(cell.col() < width - 1 && grid[cell.row()][cell.col() + 1] == null) {
            Coordinate right = new Coordinate(cell.row(), cell.col() + 1);
            neighbors.add(right);
        }

        return neighbors;
    }

    public static Coordinate getRandFromWaitList() {
        Random random = new Random();
        int randomIndex = random.nextInt(waitList.size());
        Coordinate selectedCell = waitList.get(randomIndex);

        waitList.remove(randomIndex);

        return selectedCell;
    }

    private void setCell(Cell cell) {
        grid[cell.row()][cell.col()] = cell;
    }
}
