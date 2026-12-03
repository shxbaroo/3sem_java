package by.university.lab6;

import by.university.lab6.model.*;
import by.university.lab6.service.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GreenhouseTest {
    @Test
    void purchaseEditAndSearch() {
        GreenhouseManagement greenhouse = new Greenhouse();
        Plant bush = new BushPlant("Сирень", "Европа", 120);
        Plant flower = new FloweringPlant("Тюльпан", "Азия");
        Plant indoor = new IndoorPlant("Фикус", "Азия", 3);
        greenhouse.purchase(bush);
        greenhouse.purchase(flower);
        greenhouse.purchase(indoor);
        greenhouse.editPlant(flower, "Красный тюльпан", "Азия");
        assertEquals("Красный тюльпан", flower.getName());
        assertEquals("Азия", flower.getOrigin());
        assertEquals(List.of(bush, flower, indoor), greenhouse.getPlants());
        assertEquals(List.of(flower), greenhouse.findByType(Plant.Type.FLOWERING));
        assertEquals(List.of(flower, indoor), greenhouse.findByOrigin(" азия "));
        assertTrue(greenhouse.findByOrigin("Африка").isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> greenhouse.getPlants().clear());
        assertThrows(IllegalArgumentException.class, () -> greenhouse.purchase(bush));
        assertThrows(NullPointerException.class, () -> greenhouse.purchase(null));
        assertThrows(NullPointerException.class, () -> greenhouse.findByType(null));
        assertThrows(NullPointerException.class, () -> greenhouse.findByOrigin(null));
        assertThrows(IllegalArgumentException.class,
                () -> greenhouse.editPlant(new FloweringPlant("Роза", "Азия"), "Роза", "Европа"));
        assertTrue(flower.toString().contains("Красный тюльпан"));
    }

    @Test
    void wateringAndClimate() {
        GreenhouseManagement greenhouse = new Greenhouse();
        Plant bush = new BushPlant("Сирень", "Европа", 120);
        Plant flower = new FloweringPlant("Тюльпан", "Азия");
        greenhouse.purchase(bush);
        greenhouse.purchase(flower);
        greenhouse.waterAll(0.5);
        greenhouse.waterAll(0.25);
        assertEquals(0.75, bush.getTotalWater(), 0.00001);
        assertEquals(0.75, flower.getTotalWater(), 0.00001);
        greenhouse.setTemperature(24);
        greenhouse.setLighting(14);
        assertEquals(24, greenhouse.getTemperature(), 0.00001);
        assertEquals(14, greenhouse.getLighting());
        assertThrows(IllegalArgumentException.class, () -> greenhouse.waterAll(-1));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.waterAll(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.setTemperature(51));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.setTemperature(-11));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.setTemperature(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.setLighting(-1));
        assertThrows(IllegalArgumentException.class, () -> greenhouse.setLighting(25));
        assertEquals(14, greenhouse.getLighting());
        assertEquals(24, greenhouse.getTemperature(), 0.00001);
    }

    @Test
    void removePlantsOfType() {
        GreenhouseManagement greenhouse = new Greenhouse();
        Plant indoor = new IndoorPlant("Фикус", "Азия", 3);
        greenhouse.purchase(new BushPlant("Сирень", "Европа", 120));
        greenhouse.purchase(new BushPlant("Барбарис", "Азия", 90));
        greenhouse.purchase(indoor);
        assertEquals(2, greenhouse.removeByType(Plant.Type.BUSH));
        assertEquals(List.of(indoor), greenhouse.getPlants());
        assertEquals(0, greenhouse.removeByType(Plant.Type.BUSH));
        assertThrows(NullPointerException.class, () -> greenhouse.removeByType(null));
    }

    @Test
    void specializedMethods() {
        BushPlant bush = new BushPlant("Сирень", "Европа", 120);
        FloweringPlant flower = new FloweringPlant("Тюльпан", "Азия");
        IndoorPlant indoor = new IndoorPlant("Фикус", "Азия", 3);
        bush.prune(20);
        assertEquals(100, bush.getHeight(), 0.00001);
        assertFalse(flower.isFlowering());
        flower.stimulateFlowering();
        assertTrue(flower.isFlowering());
        indoor.repot(5);
        assertEquals(5, indoor.getPotVolume(), 0.00001);
        assertEquals(Plant.Type.BUSH, bush.getType());
        assertEquals(Plant.Type.FLOWERING, flower.getType());
        assertEquals(Plant.Type.INDOOR, indoor.getType());
        assertThrows(IllegalArgumentException.class, () -> bush.prune(100));
        assertThrows(IllegalArgumentException.class, () -> bush.prune(0));
        assertThrows(IllegalArgumentException.class, () -> bush.prune(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> indoor.repot(-1));
        assertThrows(IllegalArgumentException.class, () -> indoor.repot(Double.POSITIVE_INFINITY));
    }

    @Test
    void invalidPlantData() {
        assertThrows(IllegalArgumentException.class, () -> new BushPlant("", "Европа", 120));
        assertThrows(IllegalArgumentException.class, () -> new BushPlant(null, "Европа", 120));
        assertThrows(IllegalArgumentException.class, () -> new BushPlant("Сирень", null, 120));
        assertThrows(IllegalArgumentException.class, () -> new BushPlant("Сирень", " ", 120));
        assertThrows(IllegalArgumentException.class, () -> new BushPlant("Сирень", "Европа", 0));
        assertThrows(IllegalArgumentException.class, () -> new BushPlant("Сирень", "Европа", Double.NaN));
        Plant plant = new FloweringPlant("Тюльпан", "Азия");
        assertThrows(IllegalArgumentException.class, () -> plant.updateInfo("", "Азия"));
        assertEquals("Тюльпан", plant.getName());
        assertThrows(IllegalArgumentException.class, () -> plant.water(0));
        assertThrows(IllegalArgumentException.class, () -> plant.water(Double.NaN));
        plant.water(Double.MAX_VALUE);
        assertThrows(IllegalArgumentException.class, () -> plant.water(Double.MAX_VALUE));
    }

    @Test
    void applicationRuns() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}
