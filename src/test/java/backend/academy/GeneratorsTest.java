package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import org.junit.jupiter.api.Test;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generators.KruskalGenerate;
import backend.academy.logic.generators.PrimGenerator;
import backend.academy.logic.generators.intefaces.Generator;

public class GeneratorsTest {

    @Test
    public void PrimGenerationTest_CheckConnectivity() {
        Generator generator = new PrimGenerator();
        Maze maze = generator.generate(5, 5);

        ArrayList<Coordinate> allPassages = maze.getAllPassages();
        
        Coordinate first = allPassages.getFirst();
        ArrayList<Coordinate> visited = new ArrayList<>();
        Queue<Coordinate> queue = new LinkedList<>();
        queue.add(first);

        while (!queue.isEmpty()) {
            Coordinate cur = queue.poll();
            visited.add(cur);

            ArrayList<Coordinate> newNeighbors = new ArrayList<>(maze.getPassageNeighbors(cur));
            newNeighbors.removeIf(visited::contains);

            queue.addAll(newNeighbors);
        }

        assertEquals(allPassages.size(), visited.size());
        assertTrue(visited.containsAll(allPassages));
    }

    @Test
    public void KruskalGenerationTest_CheckConnectivity() {
        Generator generator = new KruskalGenerate();
        Maze maze = generator.generate(5, 5);

        ArrayList<Coordinate> allPassages = maze.getAllPassages();
        
        Coordinate first = allPassages.getFirst();
        ArrayList<Coordinate> visited = new ArrayList<>();
        Queue<Coordinate> queue = new LinkedList<>();
        queue.add(first);

        while (!queue.isEmpty()) {
            Coordinate cur = queue.poll();
            visited.add(cur);

            ArrayList<Coordinate> newNeighbors = new ArrayList<>(maze.getPassageNeighbors(cur));
            newNeighbors.removeIf(visited::contains);

            queue.addAll(newNeighbors);
        }

        assertEquals(allPassages.size(), visited.size());
        assertTrue(visited.containsAll(allPassages));
    }
}
