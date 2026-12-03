package by.university.lab6.service;

import by.university.lab6.model.Plant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Greenhouse implements GreenhouseManagement {
    private final List<Plant> plants = new ArrayList<>();
    private double temperature = 22;
    private int lighting = 12;

    @Override
    public void purchase(Plant plant) {
        Objects.requireNonNull(plant, "Растение не задано");
        if (plants.contains(plant)) {
            throw new IllegalArgumentException("Растение уже в оранжерее");
        }
        plants.add(plant);
    }

    @Override
    public void editPlant(Plant plant, String name, String origin) {
        if (!plants.contains(plant)) {
            throw new IllegalArgumentException("Растение не найдено");
        }
        plant.updateInfo(name, origin);
    }

    @Override
    public List<Plant> getPlants() {
        return List.copyOf(plants);
    }

    @Override
    public List<Plant> findByType(Plant.Type type) {
        Objects.requireNonNull(type, "Вид не задан");
        return plants.stream().filter(plant -> plant.getType() == type).toList();
    }

    @Override
    public List<Plant> findByOrigin(String origin) {
        Objects.requireNonNull(origin, "Происхождение не задано");
        return plants.stream()
                .filter(plant -> plant.getOrigin().equalsIgnoreCase(origin.trim()))
                .toList();
    }

    @Override
    public void waterAll(double litersPerPlant) {
        if (!Double.isFinite(litersPerPlant) || litersPerPlant <= 0) {
            throw new IllegalArgumentException("Некорректный объём воды");
        }
        plants.forEach(plant -> plant.water(litersPerPlant));
    }

    @Override
    public void setTemperature(double temperature) {
        if (!Double.isFinite(temperature) || temperature < -10 || temperature > 50) {
            throw new IllegalArgumentException("Температура должна быть от -10 до 50 °C");
        }
        this.temperature = temperature;
    }

    @Override
    public double getTemperature() {
        return temperature;
    }

    @Override
    public void setLighting(int hours) {
        if (hours < 0 || hours > 24) {
            throw new IllegalArgumentException("Освещение должно быть от 0 до 24 часов");
        }
        lighting = hours;
    }

    @Override
    public int getLighting() {
        return lighting;
    }

    @Override
    public int removeByType(Plant.Type type) {
        Objects.requireNonNull(type, "Вид не задан");
        int before = plants.size();
        plants.removeIf(plant -> plant.getType() == type);
        return before - plants.size();
    }
}
