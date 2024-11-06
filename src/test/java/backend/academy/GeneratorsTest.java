package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.junit.jupiter.api.Test;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generator.KruskalGenerator;
import backend.academy.logic.generator.PrimGenerator;
import backend.academy.logic.generator.api.Generator;

public class GeneratorsTest {
    @Test
    public void PrimGenerationTest_CheckConnectivity() {
        Generator generator = new PrimGenerator();

        Maze maze = generator.generate(5, 5);

        List<Coordinate> connectArea = getConnectivityArea(maze);
        List<Coordinate> allPassages = maze.getAllPassages();

        assertEquals(allPassages.size(), connectArea.size());
        assertTrue(connectArea.containsAll(allPassages));
    }

    @Test
    public void KruskalGenerationTest_CheckConnectivity() {
        Generator generator = new KruskalGenerator();
        Maze maze = generator.generate(5, 5);

        List<Coordinate> connectArea = getConnectivityArea(maze);
        List<Coordinate> allPassages = maze.getAllPassages();

        assertEquals(allPassages.size(), connectArea.size());
        assertTrue(connectArea.containsAll(allPassages));
    }

    private List<Coordinate> getConnectivityArea(Maze maze) {
        List<Coordinate> allPassages = maze.getAllPassages();

        Coordinate first = allPassages.getFirst();
        List<Coordinate> visited = new ArrayList<>();
        Queue<Coordinate> queue = new LinkedList<>();
        queue.add(first);

        while (!queue.isEmpty()) {
            Coordinate cur = queue.poll();
            visited.add(cur);

            List<Coordinate> newNeighbors = new ArrayList<>(maze.getPassageNeighbors(cur));
            newNeighbors.removeIf(visited::contains);

            queue.addAll(newNeighbors);
        }

        return visited;
    }
}
