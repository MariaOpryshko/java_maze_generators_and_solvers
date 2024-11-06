package backend.academy.logic.solver.api;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import java.util.List;

public interface Solver {
    List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end);
}
