package by.university.lab7;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.function.Function;

public class Task28 {
    @FunctionalInterface
    public interface TimeConverter {
        String convert(String time);
    }

    private static final DateTimeFormatter INPUT = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("h:mm[:ss] a")
            .toFormatter(Locale.ENGLISH)
            .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter HOURS_MINUTES =
            DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);

    private static final DateTimeFormatter HOURS_MINUTES_SECONDS =
            DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);

    public static final TimeConverter CUSTOM = time -> convertTime(time);
    public static final Function<String, String> STANDARD = time -> convertTime(time);

    private static String convertTime(String time) {
        String normalized = time.trim().replaceFirst("(?i)\\s*(AM|PM)$", " $1");
        LocalTime parsed = LocalTime.parse(normalized, INPUT);
        long colons = normalized.chars().filter(symbol -> symbol == ':').count();
        return parsed.format(colons == 2 ? HOURS_MINUTES_SECONDS : HOURS_MINUTES);
    }
}
