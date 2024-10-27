package backend.academy.data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public final class Maze {
    private final int height;
    private final int width;
    private Cell[][] grid;

    public Maze(int height, int width) {
        this.height = height;
        this.width = width;
        initGrid();
    }

    private void initGrid() {
        this.grid = new Cell[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.grid[i][j] = new Cell(i, j, null);
            }
        }
    }

    public ArrayList<Cell> getNeighbors(Cell cell) {
        ArrayList<Cell> neighbors = new ArrayList<>();

        if (cell.row() > 0) {
            Cell up = getCell(new Coordinate(cell.row() - 1, cell.col()));
            neighbors.add(up);
        }

        if (cell.row() < height - 1) {
            Cell down = getCell(new Coordinate(cell.row() + 1, cell.col()));
            neighbors.add(down);
        }

        if (cell.col() > 0) {
            Cell left = getCell(new Coordinate(cell.row(), cell.col() - 1));
            neighbors.add(left);
        }

        if (cell.col() < width - 1) {
            Cell right = getCell(new Coordinate(cell.row(), cell.col() + 1));
            neighbors.add(right);
        }

        return neighbors;
    }

    public ArrayList<Cell> getPassageNeighbors(Cell cell) {
        ArrayList<Cell> passageNeighbors = getNeighbors(cell);
        passageNeighbors.removeIf(locCell -> locCell.type() != Cell.Type.PASSAGE);

        return passageNeighbors;
    }

    public ArrayList<Coordinate> getPassageNeighbors(Coordinate coordinate) {
        Cell cell = new Cell(coordinate.row(), coordinate.col(), null);

        List<Cell> passageNeighbors = getPassageNeighbors(cell);

        ArrayList<Coordinate> neighborsCoordinates = passageNeighbors.stream()
            .map(locCell -> new Coordinate(locCell.row(), locCell.col()))
            .collect(Collectors.toCollection(ArrayList::new));

        return neighborsCoordinates;
    }

    public ArrayList<Coordinate> getUnsetNeighbors(Coordinate coordinate) {
        Cell cell = new Cell(coordinate.row(), coordinate.col(), null);

        List<Cell> passageNeighbors = getNeighbors(cell)
            .stream()
            .filter(neighbor -> neighbor.type() == null)
            .collect(Collectors.toList());

        ArrayList<Coordinate> neighborsCoordinates = passageNeighbors.stream()
            .map(locCell -> new Coordinate(locCell.row(), locCell.col()))
            .collect(Collectors.toCollection(ArrayList::new));

        return neighborsCoordinates;
    }

    public ArrayList<Coordinate> getAllPassages() {
        ArrayList<Coordinate> passages = new ArrayList<>();

        for (Cell[] row : grid) {
            for (Cell cell : row) {
                if (cell != null && cell.type() == Cell.Type.PASSAGE) {
                    passages.add(new Coordinate(cell.row(), cell.col()));
                }
            }
        }

        return passages;
    }

    public Cell getCell(Coordinate coordinate) {
        return grid[coordinate.row()][coordinate.col()];
    }

    public void setCell(Cell cell) {
        grid[cell.row()][cell.col()] = cell;
    }
}
