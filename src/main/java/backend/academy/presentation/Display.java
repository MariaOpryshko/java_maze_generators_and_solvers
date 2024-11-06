package backend.academy.presentation;

import backend.academy.data.Coordinate;
import backend.academy.data.Maze;
import backend.academy.data.api.NumberedOption;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Display {
    private final Scanner scanner;
    private final PrintStream out;

    private static final String INVALID_INPUT_MESSAGE = "Invalid input";

    public Display(Scanner scanner) {
        this.scanner = scanner;
        this.out = System.out;
    }

    public <T extends Enum<T> & NumberedOption> T chooseFromEnum(String message, Class<T> enumClass) {
        T choice = null;

        while (choice == null) {
            out.println(message);

            // отображение вариантов выбора
            NumberedOption.displayOptions(enumClass);

            String input = scanner.nextLine().trim();

            // парсер ввода пользователя, null если ввод некорректный
            choice = NumberedOption.parseInput(enumClass, input);

            if (choice == null) {
                out.println(INVALID_INPUT_MESSAGE);
            }
        }

        return choice;
    }

    public int chooseInt(String message, int minValue, int maxValue) {

        StringBuilder chooseMsg = new StringBuilder();
        chooseMsg.append(message)
                 .append(System.lineSeparator())
                 .append(minValue)
                 .append(" ... ")
                 .append(maxValue);

        out.println(chooseMsg);

        int choice = scanner.nextInt();
        scanner.nextLine();

        while (choice < minValue || choice > maxValue) {
            out.println(INVALID_INPUT_MESSAGE);
            out.println(chooseMsg);

            choice = scanner.nextInt();
            scanner.nextLine();
        }

        return choice;
    }

    public void showMaze(Maze maze, List<Coordinate> path) {
        RenderImpl render = new RenderImpl();
        String mazePic = render.render(maze, path);

        out.print(mazePic);
    }
}
