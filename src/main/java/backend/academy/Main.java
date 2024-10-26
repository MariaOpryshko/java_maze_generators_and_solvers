package backend.academy;

import backend.academy.logic.Engine;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));

        Engine engine = new Engine(scanner);
        engine.start();
    }
}
