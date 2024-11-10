package backend.academy.logic;

import backend.academy.data.Coordinate;
import backend.academy.data.GeneratorsType;
import backend.academy.data.Maze;
import backend.academy.data.SolversType;
import backend.academy.logic.generator.KruskalGenerator;
import backend.academy.logic.generator.PrimGenerator;
import backend.academy.logic.generator.api.Generator;
import backend.academy.logic.solver.AStarSolver;
import backend.academy.logic.solver.BFSSolver;
import backend.academy.logic.solver.api.Solver;
import backend.academy.presentation.Display;
import java.io.PrintStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Engine {
    private int mazeHeight;
    private int mazeWidth;

    private Generator generator;
    private Solver solver;

    private final Display display;

    private static final Random RANDOM = new SecureRandom();

    private static final int MIN_MAZE_HEIGHT = 10;
    private static final int MAX_MAZE_HEIGHT = 40;

    private static final int MIN_MAZE_WIDTH = 20;
    private static final int MAX_MAZE_WIDTH = 100;

    public Engine(Scanner scanner) {
        this.display = new Display(scanner);
        this.generator = null;
        this.solver = null;
        this.mazeHeight = 0;
        this.mazeWidth = 0;
    }

    public void start() {
        try {
            mazeHeight = display.chooseInt("Choose height", MIN_MAZE_HEIGHT, MAX_MAZE_HEIGHT);

            mazeWidth = display.chooseInt("Choose width", MIN_MAZE_WIDTH, MAX_MAZE_WIDTH);

            generator = chooseGenerator();

            Maze maze = generator.generate(mazeHeight, mazeWidth);

            List<Coordinate> startAndEnd = chooseStartAndEnd(maze);

            solver = chooseSolver();

            List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

            display.showMaze(maze, path);

        } catch (NoSuchElementException error) {
            PrintStream out = System.out;
            out.println("End of input");
        }
    }

    private Generator chooseGenerator() {
        GeneratorsType chosenGenerator = display.chooseFromEnum("Choose generator type", GeneratorsType.class);

        if (chosenGenerator == GeneratorsType.PRIM) {
            return new PrimGenerator();
        }
        return new KruskalGenerator();
    }

    private Solver chooseSolver() {
        SolversType chosenSolver = display.chooseFromEnum("Choose solver type", SolversType.class);

        if (chosenSolver == SolversType.BFS) {
            return new BFSSolver();
        }
        return new AStarSolver();
    }

    public List<Coordinate> chooseStartAndEnd(Maze maze) {
        List<Coordinate> passages = maze.getAllPassages();
        Coordinate start;
        Coordinate end;

        do {
            int randomIndex = RANDOM.nextInt(passages.size());
            start = passages.get(randomIndex);

            randomIndex = RANDOM.nextInt(passages.size());
            end = passages.get(randomIndex);
        } while (start.equals(end) && start.distanceTo(end) < (maze.height() + maze.width()) / 2);

        return Arrays.asList(start, end);
    }
}
