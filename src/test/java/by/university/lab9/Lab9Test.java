package by.university.lab9;

import by.university.lab9.model.*;
import by.university.lab9.service.TextParser;
import by.university.lab9.service.TextService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Lab9Test {
    private final TextParser parser = new TextParser();
    private final TextService service = new TextService();

    @Test
    void parsesParagraphsAndNormalizesSpaces() {
        Text text = parser.parse("  Что\t  такое Java?\r\nОтвет.\r\n\r\nКак дела?!");
        assertEquals(2, text.paragraphs().size());
        assertEquals(3, text.sentences().size());
        assertEquals("Что такое Java?", text.sentences().get(0).value());
        assertTrue(text.sentences().get(0).isQuestion());
        assertFalse(text.sentences().get(1).isQuestion());
        assertTrue(text.sentences().get(2).isQuestion());
    }

    @Test
    void parsesLexemes() {
        Sentence sentence = parser.parse("Java, 2?").sentences().get(0);
        assertEquals(4, sentence.lexemes().size());
        assertInstanceOf(Word.class, sentence.lexemes().get(0));
        assertInstanceOf(Punctuation.class, sentence.lexemes().get(1));
        assertInstanceOf(Symbol.class, sentence.lexemes().get(2));
        assertEquals(",", sentence.lexemes().get(1).value());
        assertEquals("2", sentence.lexemes().get(2).value());
        assertEquals(4, sentence.words().get(0).length());
    }

    @Test
    void findsUniqueWordsOnlyInQuestions() {
        Text text = parser.parse("Java код! Что такое Java? Как язык JAVA работает? Какие типы есть?");
        assertEquals(List.of("Java", "язык", "типы", "есть"), service.findQuestionWords(text, 4));
    }

    @Test
    void handlesEmptyTextAndNoMatches() {
        assertEquals(List.of(), service.findQuestionWords(parser.parse(" \n\t "), 4));
        assertEquals(List.of(), service.findQuestionWords(parser.parse("Java. Как?"), 4));
    }

    @Test
    void handlesQuotesAndUnfinishedSentences() {
        Text text = parser.parse("«Что такое Java?» Код работает. Текст без точки");
        assertEquals(3, text.sentences().size());
        assertEquals(List.of("Java"), service.findQuestionWords(text, 4));
    }

    @Test
    void rejectsInvalidLength() {
        assertThrows(IllegalArgumentException.class, () -> service.findQuestionWords(parser.parse("Что?"), 0));
    }

    @Test
    void readsAndWritesFiles(@TempDir Path directory) throws IOException {
        Path input = directory.resolve("input.txt");
        Path output = directory.resolve("output.txt");
        Files.writeString(input, "Что такое Java? Как язык JAVA работает?");
        assertEquals(List.of("Java", "язык"), Main.run(input, output, 4));
        assertEquals("Java\nязык\n", Files.readString(output));
        Main.run(input, output, 20);
        assertEquals("", Files.readString(output));
    }
}
