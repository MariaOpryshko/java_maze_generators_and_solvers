package backend.academy.logic.interfaces;

import java.util.List;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;

public interface Solver {
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end);
}
