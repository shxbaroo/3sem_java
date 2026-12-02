package by.university.lab4.model;

public class FruitVegetable extends Vegetable {
    private final String ripeness;

    public FruitVegetable(String name, double weight, double caloriesPer100g, String ripeness) {
        super(name, weight, caloriesPer100g);
        if (ripeness == null || ripeness.isBlank()) {
            throw new IllegalArgumentException("Не указано дополнительное свойство");
        }
        this.ripeness = ripeness;
    }

    @Override
    public String getDescription() {
        return "Степень зрелости: " + ripeness;
    }
}
