package by.university.lab9.model;

import java.util.List;
import java.util.stream.Collectors;

public class Word implements Lexeme {
    private final List<Symbol> symbols;

    public Word(String value) {
        symbols = value.codePoints().mapToObj(Symbol::new).toList();
    }

    public int length() {
        return symbols.size();
    }

    @Override
    public String value() {
        return symbols.stream().map(Symbol::value).collect(Collectors.joining());
    }
}
