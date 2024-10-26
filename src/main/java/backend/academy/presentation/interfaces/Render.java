package backend.academy.presentation.interfaces;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import java.util.List;

public interface Render {
    String render(Maze maze);

    String render(Maze maze, List<Coordinate> path);
}
