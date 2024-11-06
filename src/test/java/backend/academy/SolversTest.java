package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.Engine;
import backend.academy.logic.generator.KruskalGenerator;
import backend.academy.logic.generator.api.Generator;
import backend.academy.logic.solver.AStarSolver;
import backend.academy.logic.solver.BFSSolver;
import backend.academy.logic.solver.api.Solver;

public class SolversTest {
    private final Maze maze;
    private final List<Coordinate> startAndEnd;
    private final List<Coordinate> allPassages;

    public SolversTest() {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Engine engine = new Engine(scanner);
        Generator generator = new KruskalGenerator();

        this.maze = generator.generate(20, 20);
        this.startAndEnd = engine.chooseStartAndEnd(maze);
        this.allPassages = maze.getAllPassages();
    }

    @Test
    public void AStarSolverTest_CheckConnectivityAndTypesOfPath() {
        Solver solver = new AStarSolver();

        List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

        List<Coordinate> passageCellsInPath = path.stream()
            .filter(allPassages::contains)
            .toList();

        boolean connectFlag = checkConnectivity(path);

        assertTrue(connectFlag);
        assertEquals(path.size(), passageCellsInPath.size());
    }

    @Test
    public void BFSSolverTest_CheckConnectivityAndTypesOfPath() {
        Solver solver = new BFSSolver();

        List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

        List<Coordinate> passageCellsInPath = path.stream()
            .filter(allPassages::contains)
            .toList();

        boolean connectFlag = checkConnectivity(path);

        assertTrue(connectFlag);
        assertEquals(path.size(), passageCellsInPath.size());
    }

    private boolean checkConnectivity(List<Coordinate> path) {
        for (int i = 0; i < path.size() - 1; i++) {

            Coordinate current = path.get(i);
            Coordinate next = path.get(i + 1);

            boolean areNeighbors = (Math.abs(current.row() - next.row()) == 1 && current.col() == next.col()) ||
                                   (Math.abs(current.col() - next.col()) == 1 && current.row() == next.row());

            if (!areNeighbors) {
                return false;
            }
        }
        return true;
    }

}
