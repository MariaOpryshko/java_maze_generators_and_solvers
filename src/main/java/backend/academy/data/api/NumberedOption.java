package backend.academy.data.api;

import java.io.PrintStream;

public interface NumberedOption {
    int getOptionNumber();

    // парсер выбранной пользователем опции
    static <T extends Enum<T> & NumberedOption> T parseInput(Class<T> enumClass, String input) {
        for (T option : enumClass.getEnumConstants()) {
            if (option.name().equalsIgnoreCase(input) || String.valueOf(option.getOptionNumber()).equals(input)) {
                return option;
            }
        }
        return null;
    }

    // отображение всех опций
    static <T extends Enum<T> & NumberedOption> void displayOptions(Class<T> enumClass) {
        for (T option : enumClass.getEnumConstants()) {
            PrintStream out = System.out;
            out.println(option.getOptionNumber() + ") " + option.name().toLowerCase());
        }
    }
}
