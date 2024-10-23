package backend.academy.logic.interfaces;

import backend.academy.data.Maze;

public interface Generator {
    public Maze generate(int height, int width);
}
