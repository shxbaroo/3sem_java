package by.university.lab8;

import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TaskA4 {
    public static String usingString(String text, int k, String insertion) {
        if (k < 1 || k > text.codePointCount(0, text.length())) {
            throw new IllegalArgumentException("Некорректная позиция k");
        }
        return text.replaceFirst("(?s)\\A(.{" + k + "})",
                "$1" + Matcher.quoteReplacement(insertion));
    }

    public static String usingStream(String text, int k, String insertion) {
        List<String> characters = Pattern.compile("(?s).")
                .matcher(text).results().map(MatchResult::group).toList();
        if (k < 1 || k > characters.size()) {
            throw new IllegalArgumentException("Некорректная позиция k");
        }
        return IntStream.range(0, characters.size())
                .mapToObj(i -> i == k - 1 ? characters.get(i) + insertion : characters.get(i))
                .collect(Collectors.joining());
    }
}
