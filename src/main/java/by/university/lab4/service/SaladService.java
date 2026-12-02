package by.university.lab4.service;

import by.university.lab4.model.Salad;
import by.university.lab4.model.Vegetable;
import java.util.List;

public class SaladService {
    public double totalCalories(Salad salad) {
        return salad.getVegetables().stream()
                .mapToDouble(v -> v.getWeight() / 100 * v.getCaloriesPer100g())
                .sum();
    }

    public List<Vegetable> sortByCalories(Salad salad) {
        return salad.getVegetables().stream()
                .sorted(new CaloriesComparator())
                .toList();
    }

    public List<Vegetable> findByCalories(Salad salad, double min, double max) {
        if (!Double.isFinite(min) || !Double.isFinite(max) || min < 0 || min > max) {
            throw new IllegalArgumentException("Некорректный диапазон");
        }
        return salad.getVegetables().stream()
                .filter(v -> v.getCaloriesPer100g() >= min && v.getCaloriesPer100g() <= max)
                .toList();
    }
}
