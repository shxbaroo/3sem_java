package by.university.lab7;

import java.time.format.DateTimeParseException;
import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        LOGGER.info("Задание 4. Делимость на 13");
        for (int number : new int[]{26, 27, -39, 0}) {
            LOGGER.info("{}: свой интерфейс = {}, стандартный = {}", number,
                    Task4.CUSTOM.test(number), Task4.STANDARD.test(number));
        }

        LOGGER.info("Задание 16. Сумма чисел разных типов");
        Number[] numbers = {10, 2.5, 3L, 1.5f};
        LOGGER.debug("Исходный массив: {}", Arrays.toString(numbers));
        LOGGER.info("Свой интерфейс: {}", Task16.CUSTOM.sum(numbers));
        LOGGER.info("Стандартный интерфейс: {}", Task16.STANDARD.applyAsDouble(numbers));

        LOGGER.info("Задание 28. Преобразование времени");
        for (String time : new String[]{"07:05:45 PM", "12:00 AM", "12:00 PM", "9:30 am", "13:00 PM"}) {
            try {
                LOGGER.info("{}: свой интерфейс = {}, стандартный = {}", time,
                        Task28.CUSTOM.convert(time), Task28.STANDARD.apply(time));
            } catch (DateTimeParseException e) {
                LOGGER.warn("Некорректное время: {}", time);
            }
        }
    }
}
