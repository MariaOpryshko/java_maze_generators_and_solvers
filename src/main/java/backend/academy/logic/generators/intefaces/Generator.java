package backend.academy.logic.generators.intefaces;

import backend.academy.data.Maze;

public interface Generator {
    Maze generate(int height, int width);
}
