package animalClasses;

import Interfaces.*;

public class Horse extends Animal implements  Racer {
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
        System.out.println("Racing with Horse!!!");
    }
}
