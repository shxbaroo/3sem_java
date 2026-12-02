package by.university.lab4.creator;

import by.university.lab4.factory.FruitCreator;
import by.university.lab4.factory.LeafCreator;
import by.university.lab4.factory.RootCreator;
import by.university.lab4.factory.VegetableCreator;
import by.university.lab4.model.Salad;
import by.university.lab4.model.Vegetable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SaladCreator {
    private static final Logger LOGGER = LogManager.getLogger(SaladCreator.class);

    public Salad create(Reader source) throws IOException {
        List<Vegetable> vegetables = new ArrayList<>();
        BufferedReader reader = new BufferedReader(source);
        String line;
        int lineNumber = 0;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }
            try {
                String[] parts = line.split(";", -1);
                if (parts.length != 5) {
                    throw new IllegalArgumentException("Ожидается 5 полей");
                }
                VegetableCreator creator = switch (parts[0].strip().toLowerCase(Locale.ROOT)) {
                    case "root" -> new RootCreator();
                    case "leaf" -> new LeafCreator();
                    case "fruit" -> new FruitCreator();
                    default -> throw new IllegalArgumentException("Неизвестный тип овоща");
                };
                Vegetable vegetable = creator.create(parts[1].strip(),
                        Double.parseDouble(parts[2].strip()),
                        Double.parseDouble(parts[3].strip()), parts[4].strip());
                vegetables.add(vegetable);
                LOGGER.debug("Добавлен овощ: {}", vegetable.getName());
            } catch (IllegalArgumentException e) {
                LOGGER.warn("Строка {} пропущена: {}", lineNumber, e.getMessage());
            }
        }
        return new Salad(vegetables);
    }
}
