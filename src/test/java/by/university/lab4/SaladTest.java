package by.university.lab4;

import by.university.lab4.creator.SaladCreator;
import by.university.lab4.model.FruitVegetable;
import by.university.lab4.model.LeafVegetable;
import by.university.lab4.model.RootVegetable;
import by.university.lab4.model.Salad;
import by.university.lab4.model.Vegetable;
import by.university.lab4.service.CaloriesComparator;
import by.university.lab4.service.SaladService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SaladTest {
    private final SaladCreator creator = new SaladCreator();
    private final SaladService service = new SaladService();

    private Salad sample() throws IOException {
        return creator.create(new StringReader("""
                root;Морковь;100;41;оранжевый
                fruit;Огурец;150;15;зрелый
                leaf;Салат;50;14;волнистая
                root;Свёкла;80;43;бордовый
                fruit;Помидор;120;18;зрелый
                """));
    }

    @Test
    void createsHierarchyAndProperties() throws IOException {
        List<Vegetable> list = sample().getVegetables();
        assertEquals(5, list.size());
        assertInstanceOf(RootVegetable.class, list.get(0));
        assertInstanceOf(FruitVegetable.class, list.get(1));
        assertInstanceOf(LeafVegetable.class, list.get(2));
        assertEquals("Морковь", list.get(0).getName());
        assertEquals(100.0, list.get(0).getWeight(), 0.0001);
        assertEquals(41.0, list.get(0).getCaloriesPer100g(), 0.0001);
        assertEquals("Цвет корнеплода: оранжевый", list.get(0).getDescription());
        assertEquals("Степень зрелости: зрелый", list.get(1).getDescription());
        assertEquals("Форма листа: волнистая", list.get(2).getDescription());
        assertThrows(UnsupportedOperationException.class, () -> list.clear());
    }

    @Test
    void skipsInvalidRecords() throws IOException {
        Salad salad = creator.create(new StringReader("""

                wrong;X;10;20;x
                root;X;abc;20;x
                root;X;-1;20;x
                root;X;10;-1;x
                root;X;NaN;20;x
                root;X;10;Infinity;x
                root;X;10;20
                root; ;10;20;x
                root;X;10;20;
                leaf;X;10;20;
                fruit;X;10;20;
                ROOT ; Good ; 50 ; 0 ; orange
                """));
        assertEquals(1, salad.getVegetables().size());
        assertEquals("Good", salad.getVegetables().get(0).getName());
    }

    @Test
    void validatesModel() {
        assertThrows(IllegalArgumentException.class,
                () -> new RootVegetable(null, 10, 20, "x"));
        assertThrows(IllegalArgumentException.class,
                () -> new RootVegetable("X", 0, 20, "x"));
        assertThrows(IllegalArgumentException.class,
                () -> new RootVegetable("X", Double.MAX_VALUE, Double.MAX_VALUE, "x"));
        assertThrows(IllegalArgumentException.class,
                () -> new RootVegetable("X", 10, 20, null));
        assertThrows(IllegalArgumentException.class,
                () -> new LeafVegetable("X", 10, 20, null));
        assertThrows(IllegalArgumentException.class,
                () -> new FruitVegetable("X", 10, 20, null));
    }

    @Test
    void calculatesCalories() throws IOException {
        assertEquals(126.5, service.totalCalories(sample()), 0.0001);
        assertEquals(0.0, service.totalCalories(new Salad(List.of())), 0.0001);
    }

    @Test
    void sortsWithoutChangingOriginal() throws IOException {
        Salad salad = sample();
        assertEquals(List.of("Салат", "Огурец", "Помидор", "Морковь", "Свёкла"),
                service.sortByCalories(salad).stream().map(Vegetable::getName).toList());
        assertEquals("Морковь", salad.getVegetables().get(0).getName());
        Vegetable vegetable = salad.getVegetables().get(0);
        assertEquals(0, new CaloriesComparator().compare(vegetable, vegetable));
    }

    @Test
    void findsInclusiveRange() throws IOException {
        Salad salad = sample();
        assertEquals(List.of("Огурец", "Помидор"), service.findByCalories(salad, 15, 18)
                .stream().map(Vegetable::getName).toList());
        assertEquals(1, service.findByCalories(salad, 14, 14).size());
        assertTrue(service.findByCalories(salad, 100, 200).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> service.findByCalories(salad, 20, 10));
        assertThrows(IllegalArgumentException.class, () -> service.findByCalories(salad, -1, 10));
        assertThrows(IllegalArgumentException.class, () -> service.findByCalories(salad, Double.NaN, 10));
        assertThrows(IllegalArgumentException.class, () -> service.findByCalories(salad, 0, Double.POSITIVE_INFINITY));
    }

    @Test
    void reportsReadError() {
        Reader broken = new Reader() {
            @Override
            public int read(char[] buffer, int offset, int length) throws IOException {
                throw new IOException("Ошибка чтения");
            }
            @Override
            public void close() {
            }
        };
        assertThrows(IOException.class, () -> creator.create(broken));
    }

    @Test
    void reportsMissingResource() {
        assertThrows(IOException.class, () -> Main.openResource(null));
    }

    @Test
    void runsApplication(@TempDir Path temp) throws IOException {
        Path valid = temp.resolve("valid.txt");
        Files.writeString(valid, "root;Морковь;100;41;оранжевый\n");
        Path empty = temp.resolve("empty.txt");
        Files.writeString(empty, "wrong\n");
        assertDoesNotThrow(() -> Main.main(new String[0]));
        assertDoesNotThrow(() -> Main.main(new String[]{valid.toString()}));
        assertDoesNotThrow(() -> Main.main(new String[]{empty.toString()}));
        assertDoesNotThrow(() -> Main.main(new String[]{temp.resolve("missing.txt").toString()}));
    }
}
