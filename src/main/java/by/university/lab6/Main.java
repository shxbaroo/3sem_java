package by.university.lab6;

import by.university.lab6.model.BushPlant;
import by.university.lab6.model.FloweringPlant;
import by.university.lab6.model.IndoorPlant;
import by.university.lab6.model.Plant;
import by.university.lab6.service.Greenhouse;
import by.university.lab6.service.GreenhouseManagement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        GreenhouseManagement greenhouse = new Greenhouse();
        BushPlant bush = new BushPlant("Сирень", "Европа", 120);
        FloweringPlant flower = new FloweringPlant("Тюльпан", "Азия");
        IndoorPlant indoor = new IndoorPlant("Фикус", "Азия", 3);

        greenhouse.purchase(bush);
        greenhouse.purchase(flower);
        greenhouse.purchase(indoor);
        LOGGER.info("Закуплено растений: {}", greenhouse.getPlants().size());

        greenhouse.editPlant(flower, "Красный тюльпан", "Азия");
        LOGGER.debug("Информация обновлена: {}", flower.getName());

        LOGGER.info("Все растения:");
        greenhouse.getPlants().forEach(plant -> LOGGER.info("{}", plant));
        LOGGER.info("Цветковые растения: {}", greenhouse.findByType(Plant.Type.FLOWERING));
        LOGGER.info("Растения из Азии: {}", greenhouse.findByOrigin("Азия"));

        greenhouse.waterAll(0.5);
        greenhouse.setTemperature(24);
        greenhouse.setLighting(14);
        LOGGER.info("Полив каждого растения: {} л", bush.getTotalWater());
        LOGGER.info("Температура: {} °C", greenhouse.getTemperature());
        LOGGER.info("Освещение: {} ч/сутки", greenhouse.getLighting());

        bush.prune(20);
        flower.stimulateFlowering();
        indoor.repot(5);
        LOGGER.info("Высота куста после обрезки: {} см", bush.getHeight());
        LOGGER.info("Стимуляция цветения: {}", flower.isFlowering());
        LOGGER.info("Новый объём горшка: {} л", indoor.getPotVolume());

        try {
            greenhouse.setLighting(30);
        } catch (IllegalArgumentException e) {
            LOGGER.warn("Настройка отклонена: {}", e.getMessage());
        }

        LOGGER.info("Удалено кустовых растений: {}", greenhouse.removeByType(Plant.Type.BUSH));
        LOGGER.info("Осталось растений: {}", greenhouse.getPlants().size());
    }
}
