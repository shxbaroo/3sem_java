package by.university.lab6.model;

public abstract class AbstractPlant implements Plant {
    private String name;
    private String origin;
    private double totalWater;

    protected AbstractPlant(String name, String origin) {
        updateInfo(name, origin);
    }

    @Override
    public final void updateInfo(String name, String origin) {
        if (name == null || name.isBlank() || origin == null || origin.isBlank()) {
            throw new IllegalArgumentException("Название и происхождение обязательны");
        }
        this.name = name.trim();
        this.origin = origin.trim();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getOrigin() {
        return origin;
    }

    @Override
    public void water(double liters) {
        if (!Double.isFinite(liters) || liters <= 0 || !Double.isFinite(totalWater + liters)) {
            throw new IllegalArgumentException("Некорректный объём воды");
        }
        totalWater += liters;
    }

    @Override
    public double getTotalWater() {
        return totalWater;
    }

    @Override
    public String toString() {
        return name + " | " + getType() + " | " + origin + " | Полив: " + totalWater + " л";
    }
}
