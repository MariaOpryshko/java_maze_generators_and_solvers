package backend.academy.logic.interfaces;

import backend.academy.data.Maze;

public interface Generator {
    Maze generate(int height, int width);
}
