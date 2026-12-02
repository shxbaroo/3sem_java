package by.university.lab4.factory;

import by.university.lab4.model.Vegetable;

public abstract class VegetableCreator {
    public abstract Vegetable create(String name, double weight, double calories, String detail);
}
