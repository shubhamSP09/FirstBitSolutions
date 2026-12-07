package animalClasses;

import Interfaces.Product;

public class Cow implements Product {
    @Override
    public void buy() {
        System.out.println("Cow bought!!!");
    }

    @Override
    public void sell() {
        System.out.println("Cow sold!!!");
    }
}
