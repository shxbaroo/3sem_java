package by.university.lab4.factory;

import by.university.lab4.model.LeafVegetable;
import by.university.lab4.model.Vegetable;

public class LeafCreator extends VegetableCreator {
    @Override
    public Vegetable create(String name, double weight, double calories, String detail) {
        return new LeafVegetable(name, weight, calories, detail);
    }
}
