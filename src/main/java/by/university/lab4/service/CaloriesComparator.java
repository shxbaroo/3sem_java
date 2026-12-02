package by.university.lab4.service;

import by.university.lab4.model.Vegetable;
import java.util.Comparator;

public class CaloriesComparator implements Comparator<Vegetable> {
    @Override
    public int compare(Vegetable first, Vegetable second) {
        return Double.compare(first.getCaloriesPer100g(), second.getCaloriesPer100g());
    }
}
