package by.university.lab7;

import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Lab7Test {
    @Test
    void divisibleByThirteen() {
        for (int number : new int[]{13, 26, -39, 0}) {
            assertTrue(Task4.CUSTOM.test(number));
            assertTrue(Task4.STANDARD.test(number));
        }
    }

    @Test
    void notDivisibleByThirteen() {
        for (int number : new int[]{1, 27, -14}) {
            assertFalse(Task4.CUSTOM.test(number));
            assertFalse(Task4.STANDARD.test(number));
        }
    }

    @Test
    void mixedNumericTypes() {
        Number[] numbers = {10, 2.5, 3L, 1.5f};
        assertEquals(17.0, Task16.CUSTOM.sum(numbers), 1e-9);
        assertEquals(17.0, Task16.STANDARD.applyAsDouble(numbers), 1e-9);
        assertEquals(2.5, Task16.CUSTOM.sum(-3, 5.5), 1e-9);
        assertEquals(2.5, Task16.STANDARD.applyAsDouble(new Number[]{-3, 5.5}), 1e-9);
    }

    @Test
    void emptyAndSingleNumber() {
        assertEquals(0.0, Task16.CUSTOM.sum(), 1e-9);
        assertEquals(0.0, Task16.STANDARD.applyAsDouble(new Number[0]), 1e-9);
        assertEquals(7.0, Task16.CUSTOM.sum(7), 1e-9);
        assertEquals(7.0, Task16.STANDARD.applyAsDouble(new Number[]{7}), 1e-9);
    }

    @Test
    void convertTime() {
        String[][] cases = {
                {"07:05:45 PM", "19:05:45"},
                {"12:00 AM", "00:00"},
                {"12:00 PM", "12:00"},
                {"9:30 am", "09:30"},
                {"1:05PM", "13:05"},
                {"12:59:59 AM", "00:59:59"}
        };
        for (String[] pair : cases) {
            assertEquals(pair[1], Task28.CUSTOM.convert(pair[0]));
            assertEquals(pair[1], Task28.STANDARD.apply(pair[0]));
        }
    }

    @Test
    void invalidTime() {
        for (String time : new String[]{"13:00 PM", "0:00 AM", "10:60 AM", "1:00:60 PM", "10:00", "abc"}) {
            assertThrows(DateTimeParseException.class, () -> Task28.CUSTOM.convert(time));
            assertThrows(DateTimeParseException.class, () -> Task28.STANDARD.apply(time));
        }
    }

    @Test
    void mainRuns() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}
