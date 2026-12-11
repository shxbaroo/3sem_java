package by.university.lab10;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class Lab10Test {
    @TempDir
    Path dir;
    private final LocalizedNumberParser parser = new LocalizedNumberParser();
    private final NumberFileService service = new NumberFileService();

    private void equalNumber(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual));
    }

    private Path file(String content) throws Exception {
        return Files.writeString(dir.resolve("numbers.txt"), content);
    }

    @Test
    void differentLocales() throws Exception {
        equalNumber("12.5", parser.parse("ru-RU;12,5"));
        equalNumber("1234.56", parser.parse("en-US;1,234.56"));
        equalNumber("1234.56", parser.parse("de-DE;1.234,56"));
        equalNumber("1234.56", parser.parse("fr-FR;1 234,56"));
        equalNumber("-2.5", parser.parse("be-BY;-2,5"));
        equalNumber("0.001", parser.parse("en-US;1e-3"));
        equalNumber("0", parser.parse("en-US;0e-100"));
    }

    @Test
    void invalidRecords() {
        for (String line : new String[]{"", "en-US;", ";12", "en-US;abc", "en-US;12abc",
                "ru-RU;12.34", "en-US;12,34", "de-DE;1,2,3", "xx-XX;12", "bad!;12",
                "en-US;NaN", "en-US;Infinity", "en-US;1;2"}) {
            assertThrows(NumberDataException.class, () -> parser.parse(line), line);
        }
    }

    @Test
    void range() throws Exception {
        equalNumber("1.7976931348623157E308", parser.parse("en-US;1.7976931348623157E308"));
        for (String value : new String[]{"1e309", "-1e309", "1e-400", "1e999999999999"}) {
            assertThrows(NumberDataException.class, () -> parser.parse("en-US;" + value));
        }
    }

    @Test
    void sumAndAverage() throws Exception {
        Statistics result = service.read(file("4\nru-RU;12,5\nen-US;10.25\nde-DE;1.234,50\nfr-FR;1 000,75\n"));
        assertEquals(4, result.valid());
        assertEquals(0, result.invalid());
        equalNumber("2258", result.sum());
        equalNumber("564.5", result.average());
    }

    @Test
    void invalidAndMissing() throws Exception {
        Statistics result = service.read(file("4\nen-US;10\nen-US;bad\n\n"));
        assertEquals(1, result.valid());
        assertEquals(2, result.invalid());
        assertEquals(1, result.missing());
        equalNumber("10", result.average());
    }

    @Test
    void extraRecords() throws Exception {
        Statistics result = service.read(file("1\nen-US;3\nen-US;100\n"));
        assertEquals(1, result.extra());
        equalNumber("3", result.sum());
    }

    @Test
    void noValidNumbers() throws Exception {
        Statistics result = service.read(file("2\nen-US;bad\n"));
        assertEquals(0, result.valid());
        assertThrows(NumberDataException.class, result::average);
    }

    @Test
    void missingFileAndInvalidHeader() throws Exception {
        assertThrows(NoSuchFileException.class, () -> service.read(dir.resolve("missing.txt")));
        for (String header : new String[]{"", "abc\n", "0\n", "-1\n"}) {
            Path path = file(header);
            assertThrows(NumberDataException.class, () -> service.read(path));
        }
    }

    @Test
    void sumDoesNotOverflow() throws Exception {
        Statistics result = service.read(file("2\nen-US;1e308\nen-US;1e308\n"));
        equalNumber("2e308", result.sum());
        equalNumber("1e308", result.average());
    }

    @Test
    void mainHandlesErrors() throws Exception {
        assertDoesNotThrow(() -> Main.main(new String[]{dir.resolve("missing.txt").toString()}));
        Path bad = file("oops\n");
        assertDoesNotThrow(() -> Main.main(new String[]{bad.toString()}));
        Path good = file("1\nen-US;2.5\n");
        assertDoesNotThrow(() -> Main.main(new String[]{good.toString()}));
    }
}
