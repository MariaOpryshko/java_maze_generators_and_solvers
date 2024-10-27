package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generators.KruskalGenerate;
import backend.academy.logic.generators.PrimGenerator;
import backend.academy.logic.generators.intefaces.Generator;
import backend.academy.logic.Engine;
import backend.academy.logic.solvers.AStarSolver;
import backend.academy.logic.solvers.BFSSolver;
import backend.academy.logic.solvers.interfaces.Solver;

public class SolversTest {
    @Test
    public void AStarSolverTest_CheckConnectivityAndTypesOfPath() {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Engine engine = new Engine(scanner);

        Generator generator = new KruskalGenerate();
        Solver solver = new AStarSolver();
        Maze maze = generator.generate(20, 20);

        ArrayList<Coordinate> allPassages = maze.getAllPassages();

        ArrayList<Coordinate> startAndEnd = engine.chooseStartAndEnd(maze);

        List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

        List<Coordinate> passageCellsInPath = path.stream()
            .filter(allPassages::contains)
            .collect(Collectors.toList());

        assertEquals(path.size(), passageCellsInPath.size());

        for (int i = 0; i < path.size() - 1; i++) {

            Coordinate current = path.get(i);
            Coordinate next = path.get(i + 1);
            
            boolean areNeighbors = (Math.abs(current.row() - next.row()) == 1 && current.col() == next.col()) || 
                                   (Math.abs(current.col() - next.col()) == 1 && current.row() == next.row());
            
            assertTrue(areNeighbors);
        }
    }

    @Test
    public void BFSSolverTest_CheckConnectivityAndTypesOfPath() {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Engine engine = new Engine(scanner);

        Generator generator = new PrimGenerator();
        Solver solver = new BFSSolver();
        Maze maze = generator.generate(20, 20);

        ArrayList<Coordinate> allPassages = maze.getAllPassages();

        ArrayList<Coordinate> startAndEnd = engine.chooseStartAndEnd(maze);

        List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

        List<Coordinate> passageCellsInPath = path.stream()
            .filter(allPassages::contains)
            .collect(Collectors.toList());

        assertEquals(path.size(), passageCellsInPath.size());

        for (int i = 0; i < path.size() - 1; i++) {

            Coordinate current = path.get(i);
            Coordinate next = path.get(i + 1);
            
            boolean areNeighbors = (Math.abs(current.row() - next.row()) == 1 && current.col() == next.col()) || 
                                   (Math.abs(current.col() - next.col()) == 1 && current.row() == next.row());
            
            assertTrue(areNeighbors);
        }
    }

}
