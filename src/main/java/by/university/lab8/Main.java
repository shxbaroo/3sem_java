package by.university.lab8;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        String text = "Привет, мир!";
        int k = 6;
        String insertion = " всем";
        LOGGER.info("А4. Исходный текст: {}", text);
        LOGGER.debug("Позиция: {}; подстрока: {}", k, insertion);
        LOGGER.info("String: {}", TaskA4.usingString(text, k, insertion));
        LOGGER.info("Stream: {}", TaskA4.usingStream(text, k, insertion));

        String poem = "У озера тихо,\nА эхо поёт.";
        LOGGER.info("А12. Стихотворение:\n{}", poem);
        LOGGER.info("String: {}", TaskA12.usingString(poem));
        LOGGER.info("Stream: {}", TaskA12.usingStream(poem));

        String sentences = "Кот любит молоко. Кот видит мышь. Мышь пьёт молоко. "
                + "Солнце светит.";
        LOGGER.info("С4. Исходный текст: {}", sentences);
        TaskC4.Result first = TaskC4.usingString(sentences);
        TaskC4.Result second = TaskC4.usingStream(sentences);
        LOGGER.info("String: {}", String.join(" ", first.kept()));
        LOGGER.info("Удалено предложений: {}", first.removed());
        LOGGER.info("Stream: {}", String.join(" ", second.kept()));
        LOGGER.info("Удалено предложений: {}", second.removed());
    }
}
