import Interfaces.Product;
import Interfaces.Racer;
import animalClasses.Cow;
import animalClasses.Horse;

class Main {
    static void main(String[] args) {
        Racer r1;
        r1 = new Horse();
        r1.race();
        Product p1;
        p1 = new Cow();
        p1.buy();
        p1.sell();
    }
}