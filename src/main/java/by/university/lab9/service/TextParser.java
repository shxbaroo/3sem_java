package by.university.lab9.service;

import by.university.lab9.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextParser {
    private static final Pattern SENTENCE = Pattern.compile(
            "[^.!?…]*[.!?…]+[»”\"’)\\]]*|[^.!?…]+$");
    private static final Pattern TOKEN = Pattern.compile("[\\p{L}\\p{M}]+|[^\\s]");

    public Text parse(String source) {
        List<Paragraph> paragraphs = new ArrayList<>();
        String normalized = source.replace("\r\n", "\n").replace('\r', '\n');

        for (String part : normalized.split("\\n(?:\\h*\\n)+")) {
            String content = part.replaceAll("[\\h\\n]+", " ").strip();
            if (content.isEmpty()) {
                continue;
            }
            List<Sentence> sentences = new ArrayList<>();
            Matcher matcher = SENTENCE.matcher(content);
            while (matcher.find()) {
                String value = matcher.group().strip();
                if (!value.isEmpty()) {
                    sentences.add(new Sentence(value, parseLexemes(value)));
                }
            }
            paragraphs.add(new Paragraph(sentences));
        }
        return new Text(paragraphs);
    }

    private List<Lexeme> parseLexemes(String value) {
        List<Lexeme> lexemes = new ArrayList<>();
        Matcher matcher = TOKEN.matcher(value);
        while (matcher.find()) {
            String token = matcher.group();
            if (Character.isLetter(token.codePointAt(0))) {
                lexemes.add(new Word(token));
            } else {
                Symbol symbol = new Symbol(token.codePointAt(0));
                if (token.matches("\\p{P}")) {
                    lexemes.add(new Punctuation(symbol));
                } else {
                    lexemes.add(symbol);
                }
            }
        }
        return lexemes;
    }
}
