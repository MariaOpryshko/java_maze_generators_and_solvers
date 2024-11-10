package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Scanner;
import org.junit.jupiter.api.Test;

import backend.academy.data.api.NumberedOption;
import backend.academy.presentation.Display;

public class DisplayTest {
    private static final int minVal = 5;
    private static final int maxVal = 10;
    private static final String message = "Choose";

    private static final int validInt = 7;
    private static final int invalidInt = 2;

    private static final String invalidInputEnum = "5";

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
    void chooseIntTest_PositiveInput() {
        Scanner scanner = mock(Scanner.class);
        Display display = new Display(scanner);

        when(scanner.nextInt()).thenReturn(validInt);

        int result = display.chooseInt(message, minVal, maxVal);

        assertEquals(result, validInt);
    }

    @Test
    void chooseIntTest_NegativeInput() {
        Scanner scanner = mock(Scanner.class);
        Display display = new Display(scanner);

        when(scanner.nextInt()).thenReturn(invalidInt, validInt);

        int result = display.chooseInt(message, minVal, maxVal);

        assertEquals(result, validInt);
    }

    @Test
    void chooseFromEnumTest_PositiveInput() {
        Scanner scanner = mock(Scanner.class);
        Display display = new Display(scanner);

        when(scanner.nextLine()).thenReturn(TestEnum.FIRST.toString());

        TestEnum result = display.chooseFromEnum(message, TestEnum.class);

        assertEquals(result, TestEnum.FIRST);
    }

    @Test
    void chooseFromEnumTest_NegativeInput() {
        Scanner scanner = mock(Scanner.class);
        Display display = new Display(scanner);

        when(scanner.nextLine()).thenReturn(invalidInputEnum, String.valueOf(TestEnum.SECOND.getOptionNumber()));

        TestEnum result = display.chooseFromEnum(message, TestEnum.class);

        assertEquals(result, TestEnum.SECOND);
    }

}
