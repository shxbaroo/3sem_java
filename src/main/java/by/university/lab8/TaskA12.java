package by.university.lab8;

import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class TaskA12 {
    private static final String VOWEL = "[аеёиоуыэюяaeiou]";
    private static final String VOWEL_WORD = "(?iu)" + VOWEL + "(?:\\p{L}*" + VOWEL + ")?";

    public static long usingString(String poem) {
        long count = 0;
        for (String word : poem.split("[^\\p{L}]+")) {
            if (word.matches(VOWEL_WORD)) {
                count++;
            }
        }
        return count;
    }

    public static long usingStream(String poem) {
        Pattern vowelWord = Pattern.compile(VOWEL_WORD);
        return Pattern.compile("\\p{L}+").matcher(poem).results()
                .map(MatchResult::group)
                .filter(word -> vowelWord.matcher(word).matches())
                .count();
    }
}
