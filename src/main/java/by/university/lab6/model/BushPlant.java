package by.university.lab6.model;

public class BushPlant extends AbstractPlant {
    private double height;

    public BushPlant(String name, String origin, double height) {
        super(name, origin);
        if (!Double.isFinite(height) || height <= 0) {
            throw new IllegalArgumentException("Высота должна быть положительной");
        }
        this.height = height;
    }

    @Override
    public Type getType() {
        return Type.BUSH;
    }

    public void prune(double centimeters) {
        if (!Double.isFinite(centimeters) || centimeters <= 0 || centimeters >= height) {
            throw new IllegalArgumentException("Некорректная длина обрезки");
        }
        height -= centimeters;
    }

    public double getHeight() {
        return height;
    }
}
