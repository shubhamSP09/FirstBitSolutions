package p1;

import java.util.concurrent.SynchronousQueue;

public class Data {
    int val;
    boolean isAvailable;

    synchronized void consume() {
        System.out.println("Consumer came to consume");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        while (!this.isAvailable){
            System.out.println("value is not present!!!");
            System.out.println("Going to waiting stage");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Consumed: " + this.val);
        isAvailable = false;

    }

    synchronized void produce() {
        System.out.println("Producer producing the value");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        this.val = 100;
        System.out.println("Value Produced: " + this.val);
        isAvailable = true;
        System.out.println("Notifying the consumer ");
        notify();
    }
}

