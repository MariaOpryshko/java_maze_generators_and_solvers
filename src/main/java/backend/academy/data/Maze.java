package backend.academy.data;

import java.util.ArrayList;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public final class Maze {
    private final int height;
    private final int width;
    private final Cell[][] grid;

    public ArrayList<Cell> getPassageNeighbors (Cell cell) {
        ArrayList<Cell> passageNeighbors = new ArrayList<Cell>();

        if (cell.row() > 0 
            && grid[cell.row() - 1][cell.col()] != null 
            && grid[cell.row() - 1][cell.col()].type() == Cell.Type.PASSAGE) {

                Cell up = grid[cell.row() - 1][cell.col()];
                passageNeighbors.add(up);
        }

        if (cell.row() < height - 1 
            && grid[cell.row() + 1][cell.col()] != null
            && grid[cell.row() + 1][cell.col()].type() == Cell.Type.PASSAGE) {

                Cell down = grid[cell.row() + 1][cell.col()];
                passageNeighbors.add(down);
        }

        if (cell.col() > 0 
            && grid[cell.row()][cell.col() - 1] != null
            && grid[cell.row()][cell.col() - 1].type() == Cell.Type.PASSAGE) {

                Cell left = grid[cell.row()][cell.col() - 1];
                passageNeighbors.add(left);
        }

        if (cell.col() < width - 1 
            && grid[cell.row()][cell.col() + 1] != null
            && grid[cell.row()][cell.col() + 1].type() == Cell.Type.PASSAGE) {

                Cell right = grid[cell.row()][cell.col() + 1];
                passageNeighbors.add(right);
        }

        return passageNeighbors;
    }

    public ArrayList<Coordinate> getPassageNeighbors (Coordinate coordinate) {
        Cell cell = new Cell(coordinate.row(), coordinate.col(), null);

        ArrayList<Cell> passageNeighbors = getPassageNeighbors(cell);   

        ArrayList<Coordinate> passageNeighborsCoordinates = passageNeighbors.stream()
            .map(с -> new Coordinate(с.row(), с.col()))
            .collect(Collectors.toCollection(ArrayList::new));

        return passageNeighborsCoordinates;
    }

    public ArrayList<Coordinate> getAllPassages() {
        ArrayList<Coordinate> passages = new ArrayList<>();

        for(Cell[] row : grid) {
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
}
