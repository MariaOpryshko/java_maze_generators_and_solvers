package backend.academy.presentation.interfaces;

import java.util.List;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;

public interface Render {
    public String render(Maze maze);
    public String render(Maze maze, List<Coordinate> path);
}