package backend.academy.presentation;

import java.util.List;

import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.presentation.interfaces.Render;

public class RenderImpl implements Render {
    @Override
    public String render(Maze maze){
        System.out.print("\u2588".repeat(maze.width() + 2));
        System.out.print(System.lineSeparator());

        for (Cell[] row : maze.grid()) {
            System.out.print("\u2588");
            for (Cell cell : row) {
                if (cell != null) {
                    if (cell.type() == Cell.Type.PASSAGE) {
                        System.out.print(" ");
                    } else {
                        System.out.print("\u2588");
                    }
                    
                } else {
                    System.out.print("\u2593");
                }
            }
            System.out.print("\u2588");
            System.out.print(System.lineSeparator());
        }
        System.out.print("\u2588".repeat(maze.width() + 2));
        System.out.print(System.lineSeparator());
        System.out.print(System.lineSeparator());
        return null;
    }

    @Override
    public String render(Maze maze, List<Coordinate> path){
        return null;
    }

}
