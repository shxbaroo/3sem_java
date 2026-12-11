package by.university.lab9.model;

public record Symbol(int codePoint) implements Lexeme {
    @Override
    public String value() {
        return new String(Character.toChars(codePoint));
    }
}
