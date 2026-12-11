package by.university.lab9.model;

import java.util.List;
import java.util.regex.Pattern;

public record Sentence(String value, List<Lexeme> lexemes) {
    private static final Pattern QUESTION = Pattern.compile(".*\\?[^\\p{L}\\p{N}]*$");

    public Sentence {
        lexemes = List.copyOf(lexemes);
    }

    public boolean isQuestion() {
        return QUESTION.matcher(value).matches();
    }

    public List<Word> words() {
        return lexemes.stream()
                .filter(Word.class::isInstance)
                .map(Word.class::cast)
                .toList();
    }
}
