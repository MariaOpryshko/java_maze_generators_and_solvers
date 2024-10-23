package backend.academy.data;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public final class Maze {
    private final int height;
    private final int width;
    private final Cell[][] grid;
}
