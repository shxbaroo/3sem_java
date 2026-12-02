package by.university.lab4.factory;

import by.university.lab4.model.RootVegetable;
import by.university.lab4.model.Vegetable;

public class RootCreator extends VegetableCreator {
    @Override
    public Vegetable create(String name, double weight, double calories, String detail) {
        return new RootVegetable(name, weight, calories, detail);
    }
}
