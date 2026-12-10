package p1;

public class Test {
    static void main(String[] args) {
//        Data d1 = new Data();
//        Producer p1 = new Producer(d1);
//        Consumer c1 = new Consumer(d1);
//        c1.start();
//        p1.start();

        Counter c1 = new Counter();

        MyThread t1 = new MyThread(c1);
        MyThread t2 = new MyThread(c1);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Count: " + c1.count);
    }
}
