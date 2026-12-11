package by.university.lab8;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class Lab8Test {
    private void checkInsertion(String text, int k, String addition, String expected) {
        assertEquals(expected, TaskA4.usingString(text, k, addition));
        assertEquals(expected, TaskA4.usingStream(text, k, addition));
    }

    private void checkPoem(String text, long expected) {
        assertEquals(expected, TaskA12.usingString(text));
        assertEquals(expected, TaskA12.usingStream(text));
    }

    private void checkSentences(String text, List<String> expected, int removed) {
        TaskC4.Result result = new TaskC4.Result(expected, removed);
        assertEquals(result, TaskC4.usingString(text));
        assertEquals(result, TaskC4.usingStream(text));
    }

    @Test
    void insertsSubstring() {
        checkInsertion("Привет, мир!", 6, " всем", "Привет всем, мир!");
        checkInsertion("abc", 1, "X", "aXbc");
        checkInsertion("abc", 3, "X", "abcX");
        checkInsertion("a\nb", 2, "$1\\", "a\n$1\\b");
        checkInsertion("а😀б", 2, "!", "а😀!б");
        checkInsertion("abc", 2, "", "abc");
    }

    @Test
    void rejectsInvalidPosition() {
        for (int k : new int[]{-1, 0, 4}) {
            assertThrows(IllegalArgumentException.class, () -> TaskA4.usingString("abc", k, "X"));
            assertThrows(IllegalArgumentException.class, () -> TaskA4.usingStream("abc", k, "X"));
        }
        assertThrows(IllegalArgumentException.class, () -> TaskA4.usingString("", 1, "X"));
        assertThrows(IllegalArgumentException.class, () -> TaskA4.usingStream("", 1, "X"));
    }

    @Test
    void countsVowelWords() {
        checkPoem("У озера тихо,\nА эхо поёт.", 4);
        checkPoem("Ё, ёлка, е, ОНА! дом, apple, sky.", 5);
        checkPoem("", 0);
        checkPoem("123 ...", 0);
    }

    @Test
    void keepsPairwiseRelatedSentences() {
        checkSentences("Кот любит молоко. Кот видит мышь. Мышь пьёт молоко. Солнце светит.",
                List.of("Кот любит молоко.", "Кот видит мышь.", "Мышь пьёт молоко."), 1);
        checkSentences("кот. КОТ! кот?", List.of("кот.", "КОТ!", "кот?"), 0);
        checkSentences("Кот. Собака. Птица.", List.of("Кот."), 2);
    }

    @Test
    void findsMaximumInsteadOfGreedySolution() {
        checkSentences("a b c. a d. b e. c f. d e f. d e f! d e f?",
                List.of("a d.", "d e f.", "d e f!", "d e f?"), 3);
    }

    @Test
    void handlesEmptyAndUnfinishedText() {
        checkSentences("   \n", List.of(), 0);
        checkSentences("Один текст", List.of("Один текст"), 0);
        checkSentences("Кот!Кот без точки", List.of("Кот!", "Кот без точки"), 0);
        checkSentences("...", List.of("..."), 0);
    }

    @Test
    void comparesWithExhaustiveSearch() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(8);
            int[] words = new int[n];
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < n; i++) {
                words[i] = 1 + random.nextInt(31);
                for (int j = 0; j < 5; j++) {
                    if ((words[i] & (1 << j)) != 0) {
                        text.append((char) ('a' + j)).append(' ');
                    }
                }
                text.append(". ");
            }
            int best = 0;
            for (int mask = 1; mask < (1 << n); mask++) {
                boolean valid = true;
                for (int i = 0; i < n; i++) {
                    for (int j = i + 1; j < n; j++) {
                        if ((mask & (1 << i)) != 0 && (mask & (1 << j)) != 0
                                && (words[i] & words[j]) == 0) {
                            valid = false;
                        }
                    }
                }
                if (valid) {
                    best = Math.max(best, Integer.bitCount(mask));
                }
            }
            TaskC4.Result result = TaskC4.usingString(text.toString());
            assertEquals(best, result.kept().size());
            assertEquals(n - best, result.removed());
            assertEquals(result, TaskC4.usingStream(text.toString()));
        }
    }

    @Test
    void runsDemo() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}
