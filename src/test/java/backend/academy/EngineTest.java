package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import backend.academy.data.Cell;
import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.Engine;
import backend.academy.logic.generators.KruskalGenerate;
import backend.academy.logic.generators.PrimGenerator;
import backend.academy.logic.generators.intefaces.Generator;
import backend.academy.logic.solvers.AStarSolver;
import backend.academy.logic.solvers.BFSSolver;
import backend.academy.logic.solvers.interfaces.Solver;

public class EngineTest {
    private static final String KRUSKAL_GENERATOR = "Kruskal";
    private static final String PRIM_GENERATOR = "Prim";

    private static final String ASTAR_GENERATOR = "A-star";
    private static final String BFS_GENERATOR = "BFS";
    
    @Test
    public void chooseGeneratorTest() {
        StringBuilder generatorsTypes = new StringBuilder();
        generatorsTypes.append(KRUSKAL_GENERATOR)
                       .append(System.lineSeparator())
                       .append(PRIM_GENERATOR);

        Scanner scanner = new Scanner(generatorsTypes.toString());
        Engine engine = new Engine(scanner);

        Generator chosenGenerator1 = engine.chooseGenerator();
        Generator chosenGenerator2 = engine.chooseGenerator();

        assertEquals(KruskalGenerate.class, chosenGenerator1.getClass());
        assertEquals(PrimGenerator.class, chosenGenerator2.getClass());
    }

    @Test
    public void chooseSolverTest() {
        StringBuilder solversTypes = new StringBuilder();
        solversTypes.append(ASTAR_GENERATOR)
                       .append(System.lineSeparator())
                       .append(BFS_GENERATOR);

        Scanner scanner = new Scanner(solversTypes.toString());
        Engine engine = new Engine(scanner);

        Solver chosenSolver1 = engine.chooseSolver();
        Solver chosenSolver2 = engine.chooseSolver();

        assertEquals(AStarSolver.class, chosenSolver1.getClass());
        assertEquals(BFSSolver.class, chosenSolver2.getClass());
    }

    @Test
    public void chooseStartAndEndTest() {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Engine engine = new Engine(scanner);

        Generator generator = new PrimGenerator();
        Maze maze = generator.generate(25, 25);

        ArrayList<Coordinate> startAndEnd = engine.chooseStartAndEnd(maze);

        Coordinate start = startAndEnd.getFirst();
        Coordinate end = startAndEnd.getLast();

        assertEquals(2, startAndEnd.size());
        assertEquals(maze.getCell(start).type(), Cell.Type.PASSAGE);
        assertEquals(maze.getCell(end).type(), Cell.Type.PASSAGE);
    }
}
