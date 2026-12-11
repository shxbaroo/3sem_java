package by.university.lab7;

import java.util.Arrays;
import java.util.function.ToDoubleFunction;

public class Task16 {
    @FunctionalInterface
    public interface NumberSum {
        double sum(Number... numbers);
    }

    public static final NumberSum CUSTOM = numbers -> {
        double result = 0;
        for (Number number : numbers) {
            result += number.doubleValue();
        }
        return result;
    };

    public static final ToDoubleFunction<Number[]> STANDARD = numbers ->
            Arrays.stream(numbers).mapToDouble(Number::doubleValue).sum();
}
