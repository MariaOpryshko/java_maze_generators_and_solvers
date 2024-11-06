package backend.academy.logic.generator.api;

import backend.academy.data.Maze;

public interface Generator {
    Maze generate(int height, int width);
}
