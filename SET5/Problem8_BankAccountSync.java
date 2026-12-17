class BankAccount {
    private int balance = 10000;

    public synchronized void withdraw(String threadName, int amount) {
        if (balance >= amount) {
            System.out.println(threadName + " is withdrawing " + amount);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println(threadName + " completed withdrawal. Remaining balance: " + balance);
        } else {
            System.out.println(threadName + " cannot withdraw " + amount + ". Insufficient balance: " + balance);
        }
    }

    public int getBalance() {
        return balance;
    }
}

class WithdrawThread extends Thread {
    private BankAccount account;
    private int amount;

    public WithdrawThread(BankAccount account, int amount, String name) {
        super(name);
        this.account = account;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(getName(), amount);
    }
}

public class Problem8_BankAccountSync {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        WithdrawThread t1 = new WithdrawThread(account, 7000, "Thread-1");
        WithdrawThread t2 = new WithdrawThread(account, 7000, "Thread-2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Final remaining balance: " + account.getBalance());
    }
}
