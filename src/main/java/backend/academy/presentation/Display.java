package backend.academy.presentation;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Supplier;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Display {
    private Scanner scanner;

    private static final int MAX_DATA_LENGTH = 5;

    public Display(Scanner scanner) {
        this.scanner = scanner;
    }

    public <T> T choose(String name, ArrayList<T> validData, Supplier<T> inputProvider) {
        PrintStream out = System.out;

        StringBuilder validDataString = new StringBuilder();
        if (validData.size() > MAX_DATA_LENGTH) {
            validDataString.append(validData.getFirst())
                           .append(" ... ")
                           .append(validData.getLast());
        } else {
            validDataString.append(validData);
        }

        StringBuilder chooseMsg = new StringBuilder();
        chooseMsg.append("Choose ")
                 .append(name)
                 .append(System.lineSeparator())
                 .append(validDataString)
                 .append(": ");
        out.println(chooseMsg);

        T choice = inputProvider.get();

        while (!validData.contains(choice)) {
            out.println("Invalid input for " + name);
            out.println(chooseMsg);

            choice = inputProvider.get();
        }
        return choice;
    }

    public void showMaze(Maze maze) {
        PrintStream out = System.out;
        RenderImpl render = new RenderImpl();
        String mazePic = render.render(maze);

        out.print(mazePic);
    }

    public void showMaze(Maze maze, List<Coordinate> path) {
        PrintStream out = System.out;
        RenderImpl render = new RenderImpl();
        String mazePic = render.render(maze, path);

        out.print(mazePic);
    }
}
