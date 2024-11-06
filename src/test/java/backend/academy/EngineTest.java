package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import backend.academy.logic.Engine;
import backend.academy.logic.generator.PrimGenerator;
import backend.academy.logic.solver.BFSSolver;

public class EngineTest {
    private final String input;
    
    private static final int mazeHeight = 20;
    private static final int mazeWidth = 20;

    private static final String primGenerator = "Prim";
    private static final String bfsSolver = "BFS";

    public EngineTest() {
        StringBuilder inputBuilder = new StringBuilder();

        inputBuilder.append(mazeHeight)
            .append(System.lineSeparator())
            .append(mazeWidth)
            .append(System.lineSeparator())
            .append(primGenerator)
            .append(System.lineSeparator())
            .append(bfsSolver)
            .append(System.lineSeparator());

        this.input = inputBuilder.toString();
    }

    @Test 
    public void startTest() {
        Scanner scanner = new Scanner(input);
        Engine engine = new Engine(scanner);
        
        engine.start();

        assertEquals(engine.mazeHeight(), mazeHeight);
        assertEquals(engine.mazeWidth(), mazeWidth);
        assertEquals(engine.generator().getClass(), PrimGenerator.class);
        assertEquals(engine.solver().getClass(), BFSSolver.class);
    }

}
