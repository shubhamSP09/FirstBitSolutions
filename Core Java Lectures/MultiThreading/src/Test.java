class Worker extends Thread {
    @Override
    public void run() {
        String alphabets = "abcdefghijklmnopqrstuvwxyz";
        for(int i = 0; i< alphabets.length(); i++) {
            System.out.print(alphabets.charAt(i) + " ");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

public class Test {
    static void main(String[] args) {
        Worker w1 = new Worker();
        w1.start();
        String number = "1234567890";
        for(int i = 0; i< number.length(); i++) {
            System.out.print(number.charAt(i) + " ");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            w1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.print("Main ended");
    }
}
