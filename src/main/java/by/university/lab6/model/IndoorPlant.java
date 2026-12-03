package by.university.lab6.model;

public class IndoorPlant extends AbstractPlant {
    private double potVolume;

    public IndoorPlant(String name, String origin, double potVolume) {
        super(name, origin);
        repot(potVolume);
    }

    @Override
    public Type getType() {
        return Type.INDOOR;
    }

    public void repot(double liters) {
        if (!Double.isFinite(liters) || liters <= 0) {
            throw new IllegalArgumentException("Объём горшка должен быть положительным");
        }
        potVolume = liters;
    }

    public double getPotVolume() {
        return potVolume;
    }
}
