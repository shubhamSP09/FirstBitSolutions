package vehicaleClasses;

import Interfaces.Racer;

public class Bike extends Vehical implements Racer {
    @Override
    public void buy() {
        System.out.println("car bought!!!");
    }

    @Override
    public void sell() {
        System.out.println("car sold!!!");
    }

    @Override
    public void race() {
        System.out.println("Racing with car!!!");
    }
}
