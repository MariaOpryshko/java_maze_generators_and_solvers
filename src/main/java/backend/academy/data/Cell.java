package backend.academy.data;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Cell {
    private int row;
    private int col;
    private Type type;

    public enum Type { WALL, PASSAGE }

    public Cell(int row, int col, Type type) {
        this.row = row;
        this.col = col;
        this.type = type;
    }

    public Coordinate toCoordinate() {
        return new Coordinate(this.row, this.col);
    }

    public boolean isEmpty() {
        return type == null;
    }
}
