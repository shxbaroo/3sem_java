package by.university.lab6.model;

public interface Plant {
    enum Type {
        BUSH, FLOWERING, INDOOR
    }

    String getName();
    String getOrigin();
    Type getType();
    void updateInfo(String name, String origin);
    void water(double liters);
    double getTotalWater();
}
