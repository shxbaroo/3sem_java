package by.university.lab9.model;

public record Punctuation(Symbol symbol) implements Lexeme {
    @Override
    public String value() {
        return symbol.value();
    }
}
