package by.university.lab4;

import by.university.lab4.creator.SaladCreator;
import by.university.lab4.model.Salad;
import by.university.lab4.model.Vegetable;
import by.university.lab4.service.SaladService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) {
        try (Reader reader = args.length == 0 ? openResource(Main.class.getResourceAsStream("/vegetables.txt"))
                : Files.newBufferedReader(Path.of(args[0]), StandardCharsets.UTF_8)) {
            Salad salad = new SaladCreator().create(reader);
            if (salad.getVegetables().isEmpty()) {
                LOGGER.error("Нет корректных ингредиентов для салата");
                return;
            }
            SaladService service = new SaladService();
            LOGGER.info("Салат готов. Количество овощей: {}", salad.getVegetables().size());
            LOGGER.info("Общая калорийность: {} ккал", format(service.totalCalories(salad)));
            LOGGER.info("Овощи по возрастанию калорийности:");
            service.sortByCalories(salad).forEach(Main::logVegetable);
            LOGGER.info("Овощи в диапазоне 15-30 ккал/100 г:");
            service.findByCalories(salad, 15, 30).forEach(Main::logVegetable);
        } catch (IOException e) {
            LOGGER.error("Ошибка чтения файла", e);
        }
    }

    static Reader openResource(InputStream input) throws IOException {
        if (input == null) {
            throw new IOException("Файл vegetables.txt не найден");
        }
        return new InputStreamReader(input, StandardCharsets.UTF_8);
    }

    private static String format(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }

    private static void logVegetable(Vegetable vegetable) {
        LOGGER.info("{} | {} г | {} ккал/100 г | {}", vegetable.getName(),
                format(vegetable.getWeight()), format(vegetable.getCaloriesPer100g()),
                vegetable.getDescription());
    }
}
