class AscendingThread extends Thread {
    public AscendingThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

class DescendingThread extends Thread {
    public DescendingThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class Problem6_ThreadClass {
    public static void main(String[] args) {
        AscendingThread t1 = new AscendingThread("Thread-Ascending");
        DescendingThread t2 = new DescendingThread("Thread-Descending");
        t1.start();
        t2.start();
    }
}
