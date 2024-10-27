package backend.academy.logic;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.logic.generators.KruskalGenerate;
import backend.academy.logic.generators.PrimGenerator;
import backend.academy.logic.generators.intefaces.Generator;
import backend.academy.logic.solvers.AStarSolver;
import backend.academy.logic.solvers.BFSSolver;
import backend.academy.logic.solvers.interfaces.Solver;
import backend.academy.presentation.Display;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Engine {
    Scanner scanner;
    Display display;

    private static final Random RANDOM = new SecureRandom();

    private static final int MIN_MAZE_HEIGHT = 5;
    private static final int MAX_MAZE_HEIGHT = 40;

    private static final int MIN_MAZE_WIDTH = 5;
    private static final int MAX_MAZE_WIDTH = 100;

    private static final String GENERATORS_TYPE = "generator";
    private static final String KRUSKAL_GENERATOR = "Kruskal";
    private static final String PRIM_GENERATOR = "Prim";
    private static final ArrayList<String> GENERATORS = new ArrayList<>(
        Arrays.asList(KRUSKAL_GENERATOR, PRIM_GENERATOR));

    private static final String SOLVERS_TYPE = "solver";
    private static final String ASTAR_GENERATOR = "A-star";
    private static final String BFS_GENERATOR = "BFS";
    private static final ArrayList<String> SOLVERS = new ArrayList<>(Arrays.asList(ASTAR_GENERATOR, BFS_GENERATOR));

    public Engine(Scanner scanner) {
        this.scanner = scanner;
        this.display = new Display(scanner);
    }

    public void start() {
        ArrayList<Integer> validHeight = IntStream.rangeClosed(MIN_MAZE_HEIGHT, MAX_MAZE_HEIGHT)
                                        .boxed()
                                        .collect(Collectors.toCollection(ArrayList::new));

        int height = display.choose("height", validHeight, scanner::nextInt);

        ArrayList<Integer> validWidth = IntStream.rangeClosed(MIN_MAZE_WIDTH, MAX_MAZE_WIDTH)
                                        .boxed()
                                        .collect(Collectors.toCollection(ArrayList::new));

        int width = display.choose("width", validWidth, scanner::nextInt);

        Generator generator = chooseGenerator();

        Maze maze = generator.generate(height, width);

        ArrayList<Coordinate> startAndEnd = chooseStartAndEnd(maze);

        Solver solver = chooseSolver();

        List<Coordinate> path = solver.solve(maze, startAndEnd.getFirst(), startAndEnd.getLast());

        display.showMaze(maze, path);
    }

    public Generator chooseGenerator() {
        String chosenGenerator = display.choose(GENERATORS_TYPE, GENERATORS, scanner::nextLine);

        if (PRIM_GENERATOR.equals(chosenGenerator)) {
            return new PrimGenerator();
        } else if (KRUSKAL_GENERATOR.equals(chosenGenerator)) {
            return new KruskalGenerate();
        }

        return null;
    }

    public Solver chooseSolver() {
        String chosenGenerator = display.choose(SOLVERS_TYPE, SOLVERS, scanner::nextLine);

        if (BFS_GENERATOR.equals(chosenGenerator)) {
            return new BFSSolver();
        } else if (ASTAR_GENERATOR.equals(chosenGenerator)) {
            return new AStarSolver();
        }

        return null;
    }

    public ArrayList<Coordinate> chooseStartAndEnd(Maze maze) {
        ArrayList<Coordinate> passages = maze.getAllPassages();
        Coordinate start;
        Coordinate end;

        do {
            int randomIndex = RANDOM.nextInt(passages.size());
            start = passages.get(randomIndex);

            randomIndex = RANDOM.nextInt(passages.size());
            end = passages.get(randomIndex);
        } while (start.equals(end) && start.distanceTo(end) < (maze.height() + maze.width()) / 2);

        return new ArrayList<>(Arrays.asList(start, end));
    }
}
