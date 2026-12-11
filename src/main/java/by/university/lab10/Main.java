package by.university.lab10;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            Path path = Path.of(args.length == 0 ? "input.txt" : args[0]);
            Statistics result = new NumberFileService().read(path);
            LOGGER.info("Ожидалось записей: {}", result.expected());
            LOGGER.info("Корректных чисел: {}", result.valid());
            LOGGER.info("Некорректных записей: {}", result.invalid());
            LOGGER.info("Отсутствующих записей: {}", result.missing());
            LOGGER.info("Лишних записей: {}", result.extra());
            LOGGER.info("Сумма: {}", result.sum().stripTrailingZeros().toPlainString());
            LOGGER.info("Среднее: {}", result.average().stripTrailingZeros().toPlainString());
        } catch (NoSuchFileException e) {
            LOGGER.error("Файл не найден: {}", e.getFile());
        } catch (IOException | InvalidPathException | SecurityException e) {
            LOGGER.error("Ошибка доступа к файлу: {}", e.getMessage());
        } catch (NumberDataException e) {
            LOGGER.error("Ошибка данных: {}", e.getMessage());
        } catch (OutOfMemoryError e) {
            LOGGER.fatal("Недостаточно памяти для обработки файла");
        }
    }
}
