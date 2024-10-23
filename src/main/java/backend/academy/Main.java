package backend.academy;

import backend.academy.data.Maze;
import backend.academy.logic.PrimGenerator;
import backend.academy.presentation.RenderImpl;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        PrimGenerator generator = new PrimGenerator();

        Maze maze = generator.generate(20, 50);
        RenderImpl render = new RenderImpl();
        render.render(maze);
    }
}
