package by.university.lab4.model;

import java.util.List;

public class Salad {
    private final List<Vegetable> vegetables;

    public Salad(List<Vegetable> vegetables) {
        this.vegetables = List.copyOf(vegetables);
    }

    public List<Vegetable> getVegetables() {
        return vegetables;
    }
}
