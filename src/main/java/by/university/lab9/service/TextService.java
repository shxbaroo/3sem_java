package by.university.lab9.service;

import by.university.lab9.model.Sentence;
import by.university.lab9.model.Text;
import by.university.lab9.model.Word;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TextService {
    public List<String> findQuestionWords(Text text, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Длина слова должна быть положительной");
        }
        Map<String, String> unique = new LinkedHashMap<>();
        for (Sentence sentence : text.sentences()) {
            if (sentence.isQuestion()) {
                for (Word word : sentence.words()) {
                    if (word.length() == length) {
                        String value = word.value();
                        unique.putIfAbsent(value.toLowerCase(Locale.ROOT), value);
                    }
                }
            }
        }
        return List.copyOf(unique.values());
    }
}
