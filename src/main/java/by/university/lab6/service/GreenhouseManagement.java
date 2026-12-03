package by.university.lab6.service;

import by.university.lab6.model.Plant;
import java.util.List;

public interface GreenhouseManagement {
    void purchase(Plant plant);
    void editPlant(Plant plant, String name, String origin);
    List<Plant> getPlants();
    List<Plant> findByType(Plant.Type type);
    List<Plant> findByOrigin(String origin);
    void waterAll(double litersPerPlant);
    void setTemperature(double temperature);
    double getTemperature();
    void setLighting(int hours);
    int getLighting();
    int removeByType(Plant.Type type);
}
