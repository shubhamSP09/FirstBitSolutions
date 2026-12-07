package animalClasses;

import Interfaces.Racer;

public class Dog extends Animal implements Racer {
    @Override
    public void buy() {
        System.out.println("Cow bought!!!");
    }

    @Override
    public void sell() {
        System.out.println("Cow sold!!!");
    }

    @Override
    public void race() {
        System.out.println("Racing with Dog!!!");
    }

}
