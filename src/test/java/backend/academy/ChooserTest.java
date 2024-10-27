package backend.academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import backend.academy.presentation.Display;

public class ChooserTest {
    String validData = "validData2";
    String invalidData = "invalidData";
    String dataType = "testData";
    ArrayList<String> validDataSet = new ArrayList<>(Arrays.asList("validData1", validData, "validData3"));

    @Test
    void chooseTest_ValidInput() {
        InputStream inputStream = System.in;
        Scanner scanner = new Scanner(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Display display = new Display(scanner);

        String result = display.choose(dataType, validDataSet, () -> validData);

        assertEquals(result, validData);
    }

    @Test
    void chooseTest_InvalidInput() {
        StringBuilder input = new StringBuilder();
        input.append(invalidData)
             .append(System.lineSeparator())
             .append(validData);

        Scanner scanner = new Scanner(input.toString());
        Display display = new Display(scanner);

        String result = display.choose(dataType, validDataSet, scanner::nextLine);

        assertEquals(result, validData);
    }

}
