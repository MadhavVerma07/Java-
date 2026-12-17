class NumberThread extends Thread {
    public NumberThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class Problem10_ThreadJoin {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread("Thread1");
        NumberThread t2 = new NumberThread("Thread2");
        NumberThread t3 = new NumberThread("Thread3");

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All threads have completed execution.");
    }
}
