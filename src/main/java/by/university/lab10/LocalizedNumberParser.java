package by.university.lab10;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

public class LocalizedNumberParser {
    private static final BigDecimal MAX = new BigDecimal(Double.MAX_VALUE);

    public BigDecimal parse(String record) throws NumberDataException {
        String[] parts = record.split(";", -1);
        if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
            throw new NumberDataException("Ожидается запись локаль;число");
        }

        String tag = parts[0].strip().replace('_', '-');
        Locale locale;
        try {
            locale = new Locale.Builder().setLanguageTag(tag).build();
        } catch (java.util.IllformedLocaleException e) {
            throw new NumberDataException("Некорректная локаль: " + tag);
        }
        if (locale.getLanguage().isEmpty() || Arrays.stream(NumberFormat.getAvailableLocales())
                .noneMatch(locale::equals)) {
            throw new NumberDataException("Неподдерживаемая локаль: " + tag);
        }

        DecimalFormat format = (DecimalFormat) NumberFormat.getNumberInstance(locale);
        DecimalFormatSymbols symbols = format.getDecimalFormatSymbols();
        char decimal = symbols.getDecimalSeparator();
        char grouping = symbols.getGroupingSeparator();
        String value = parts[1].strip().replace(symbols.getMinusSign(), '-');
        if (Character.isSpaceChar(grouping)) {
            value = value.replace(' ', grouping).replace('\u00a0', grouping)
                    .replace('\u202f', grouping);
        }
        String digits = "\\p{Nd}";
        String group = Pattern.quote(String.valueOf(grouping));
        int size = format.getGroupingSize();
        String integer = digits + "+";
        if (format.isGroupingUsed() && size > 0) {
            integer = "(?:" + integer + "|" + digits + "{1," + size + "}(?:"
                    + group + digits + "{" + size + "})+)";
        }
        String point = Pattern.quote(String.valueOf(decimal));
        String regex = "[+-]?(?:" + integer + "(?:" + point + digits + "+)?|"
                + point + digits + "+)(?:[eE][+-]?" + digits + "+)?";
        if (!value.matches(regex)) {
            throw new NumberDataException("Некорректное число для локали " + tag + ": " + value);
        }

        String normalized = value.replace(String.valueOf(grouping), "").replace(decimal, '.');
        StringBuilder ascii = new StringBuilder();
        normalized.codePoints().forEach(cp -> {
            int digit = Character.digit(cp, 10);
            if (digit >= 0) {
                ascii.append(digit);
            } else {
                ascii.appendCodePoint(cp);
            }
        });

        BigDecimal number;
        try {
            number = new BigDecimal(ascii.toString());
        } catch (NumberFormatException e) {
            throw new NumberDataException("Недопустимый формат или порядок числа");
        }
        double converted = number.doubleValue();
        if (!Double.isFinite(converted) || number.abs().compareTo(MAX) > 0
                || (converted == 0.0 && number.signum() != 0)) {
            throw new NumberDataException("Число выходит за допустимый диапазон double");
        }
        return number.signum() == 0 ? BigDecimal.ZERO : number.stripTrailingZeros();
    }
}
