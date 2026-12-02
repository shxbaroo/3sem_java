package by.university.lab4.factory;

import by.university.lab4.model.FruitVegetable;
import by.university.lab4.model.Vegetable;

public class FruitCreator extends VegetableCreator {
    @Override
    public Vegetable create(String name, double weight, double calories, String detail) {
        return new FruitVegetable(name, weight, calories, detail);
    }
}
