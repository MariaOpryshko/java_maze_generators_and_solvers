package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Scanner;
import org.junit.jupiter.api.Test;
import backend.academy.logic.Engine;
import backend.academy.logic.generator.PrimGenerator;
import backend.academy.logic.solver.BFSSolver;

public class EngineTest {
    private static final int mazeHeight = 20;
    private static final int mazeWidth = 20;

    private static final String primGenerator = "Prim";
    private static final String bfsSolver = "BFS";

    @Test 
    public void startTest() {
        Scanner scanner = mock(Scanner.class);
        Engine engine = new Engine(scanner);

        when(scanner.nextInt()).thenReturn(mazeHeight, mazeWidth);
        when(scanner.nextLine()).thenReturn( "", "", primGenerator, bfsSolver);
        
        engine.start();

        assertEquals(engine.mazeHeight(), mazeHeight);
        assertEquals(engine.mazeWidth(), mazeWidth);
        assertEquals(engine.generator().getClass(), PrimGenerator.class);
        assertEquals(engine.solver().getClass(), BFSSolver.class);
    }

}
