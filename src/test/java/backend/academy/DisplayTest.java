package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

import backend.academy.data.api.NumberedOption;
import backend.academy.presentation.Display;

public class DisplayTest {
    private static final int minVal = 5;
    private static final int maxVal = 10;
    private static final String message = "Choose";

    private static final String validInputInt = "7\n";
    private static final String invalidInputInt = "2\n5\n";

    private static final String validInputEnum = "First\n";
    private static final String invalidInputEnum = "5\n2\n";

    private enum TestEnum implements NumberedOption {
        FIRST(1), SECOND(2);

        private final int optionNumber;

        TestEnum(int optionNumber) {
            this.optionNumber = optionNumber;
        }

        @Override
        public int getOptionNumber() {
            return optionNumber;
        }
    }

    @Test
    void chooseIntTest_PositivInput() {
        Scanner scanner = new Scanner(validInputInt);
        Display display = new Display(scanner);

        int result = display.chooseInt(message, minVal, maxVal);

        assertEquals(result, 7);
    }

    @Test
    void chooseIntTest_NegativeInput() {
        Scanner scanner = new Scanner(invalidInputInt);
        Display display = new Display(scanner);

        int result = display.chooseInt(message, minVal, maxVal);

        assertEquals(result, 5);
    }

    @Test
    void chooseFromEnumTest_PositiveInput() {
        Scanner scanner = new Scanner(validInputEnum);
        Display display = new Display(scanner);

        TestEnum result = display.chooseFromEnum(message, TestEnum.class);

        assertEquals(result, TestEnum.FIRST);
    }

    @Test
    void chooseFromEnumTest_NegatveInput() {
        Scanner scanner = new Scanner(invalidInputEnum);
        Display display = new Display(scanner);

        TestEnum result = display.chooseFromEnum(message, TestEnum.class);

        assertEquals(result, TestEnum.SECOND);
    }

}
