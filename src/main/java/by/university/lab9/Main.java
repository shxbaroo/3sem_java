package by.university.lab9;

import by.university.lab9.model.Text;
import by.university.lab9.service.TextParser;
import by.university.lab9.service.TextService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws IOException {
        try {
            int length = args.length == 0 ? 4 : Integer.parseInt(args[0]);
            run(Path.of("input.txt"), Path.of("output.txt"), length);
        } catch (IllegalArgumentException | IOException e) {
            LOGGER.error("Ошибка обработки текста: {}", e.getMessage());
            throw e;
        }
    }

    public static List<String> run(Path input, Path output, int length) throws IOException {
        String source = Files.readString(input, StandardCharsets.UTF_8);
        Text text = new TextParser().parse(source);
        LOGGER.debug("Абзацев: {}, предложений: {}", text.paragraphs().size(), text.sentences().size());
        List<String> words = new TextService().findQuestionWords(text, length);
        Files.writeString(output, String.join("\n", words) + (words.isEmpty() ? "" : "\n"),
                StandardCharsets.UTF_8);
        LOGGER.info("Длина слова: {}", length);
        LOGGER.info("Найдено уникальных слов: {}", words.size());
        words.forEach(word -> LOGGER.info("{}", word));
        if (words.isEmpty()) {
            LOGGER.warn("Подходящих слов нет");
        }
        LOGGER.info("Результат записан в {}", output);
        return words;
    }
}
