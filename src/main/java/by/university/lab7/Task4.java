package by.university.lab7;

import java.util.function.IntPredicate;

public class Task4 {
    @FunctionalInterface
    public interface NumberCheck {
        boolean test(int number);
    }

    public static final NumberCheck CUSTOM = number -> number % 13 == 0;
    public static final IntPredicate STANDARD = number -> number % 13 == 0;
}
