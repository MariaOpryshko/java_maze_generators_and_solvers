package backend.academy.logic.solvers.interfaces;

import backend.academy.data.Coordinate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface PathConstructor {
    default List<Coordinate> constructPath(Coordinate start, Coordinate end, Map<Coordinate, Coordinate> pathMemory) {
        List<Coordinate> path = new ArrayList<>(pathMemory.size());
        path.add(end);

        Coordinate curCoordinate = path.getLast();

        while (!curCoordinate.equals(start)) {
            Coordinate nextCoordinate = pathMemory.get(curCoordinate);

            path.add(nextCoordinate);
            curCoordinate = nextCoordinate;
        }

        return path.reversed();
    }
}
