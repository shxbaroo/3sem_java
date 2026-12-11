package by.university.lab10;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class NumberFileService {
    private static final Logger LOGGER = LogManager.getLogger(NumberFileService.class);
    private final LocalizedNumberParser parser = new LocalizedNumberParser();

    public Statistics read(Path path) throws IOException, NumberDataException {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (header == null) {
                throw new NumberDataException("Файл пуст: отсутствует количество N");
            }
            int expected;
            try {
                expected = Integer.parseInt(header.strip());
            } catch (NumberFormatException e) {
                throw new NumberDataException("Первая строка должна содержать целое N");
            }
            if (expected <= 0) {
                throw new NumberDataException("Количество N должно быть положительным");
            }

            long valid = 0;
            long invalid = 0;
            long read = 0;
            long extra = 0;
            BigDecimal sum = BigDecimal.ZERO;
            String line;
            while ((line = reader.readLine()) != null) {
                read++;
                if (read > expected) {
                    extra++;
                    LOGGER.warn("Лишняя запись в строке {}", read + 1);
                    continue;
                }
                try {
                    BigDecimal number = parser.parse(line);
                    sum = sum.add(number);
                    valid++;
                    LOGGER.debug("Строка {}: {}", read + 1, number);
                } catch (NumberDataException e) {
                    invalid++;
                    LOGGER.warn("Строка {} пропущена: {}", read + 1, e.getMessage());
                }
            }
            long missing = Math.max(0, expected - read);
            if (missing > 0) {
                LOGGER.warn("В файле отсутствует записей: {}", missing);
            }
            return new Statistics(expected, valid, invalid, missing, extra, sum);
        }
    }
}
