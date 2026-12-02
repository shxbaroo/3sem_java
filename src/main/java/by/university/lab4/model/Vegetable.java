package by.university.lab4.model;

public abstract class Vegetable {
    private final String name;
    private final double weight;
    private final double caloriesPer100g;

    protected Vegetable(String name, double weight, double caloriesPer100g) {
        if (name == null || name.isBlank() || !Double.isFinite(weight)
                || weight <= 0 || !Double.isFinite(caloriesPer100g)
                || caloriesPer100g < 0 || !Double.isFinite(weight / 100 * caloriesPer100g)) {
            throw new IllegalArgumentException("Некорректные данные овоща");
        }
        this.name = name;
        this.weight = weight;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getCaloriesPer100g() {
        return caloriesPer100g;
    }

    public abstract String getDescription();
}
