package by.university.lab4.model;

public class RootVegetable extends Vegetable {
    private final String rootColor;

    public RootVegetable(String name, double weight, double caloriesPer100g, String rootColor) {
        super(name, weight, caloriesPer100g);
        if (rootColor == null || rootColor.isBlank()) {
            throw new IllegalArgumentException("Не указано дополнительное свойство");
        }
        this.rootColor = rootColor;
    }

    @Override
    public String getDescription() {
        return "Цвет корнеплода: " + rootColor;
    }
}
