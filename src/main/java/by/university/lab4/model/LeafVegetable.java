package by.university.lab4.model;

public class LeafVegetable extends Vegetable {
    private final String leafShape;

    public LeafVegetable(String name, double weight, double caloriesPer100g, String leafShape) {
        super(name, weight, caloriesPer100g);
        if (leafShape == null || leafShape.isBlank()) {
            throw new IllegalArgumentException("Не указано дополнительное свойство");
        }
        this.leafShape = leafShape;
    }

    @Override
    public String getDescription() {
        return "Форма листа: " + leafShape;
    }
}
