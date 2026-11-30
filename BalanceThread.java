class BalanceCounter{
    int balance = 0;
    public synchronized void deposit(int n){
        balance += n;
        System.out.println("Deposit : " + n + " Balance : " + balance);
    }
    public synchronized void withdraw(int n){
        balance -= n;
        System.out.println("Withdrawl : " + n + " Balance : " + balance);
    }
}

public class BalanceThread {
    public static void main(String[] args) throws InterruptedException {
        BalanceCounter b1 = new BalanceCounter();
        Thread t1 = new Thread(() -> {
            b1.deposit(100);
            b1.deposit(200);
        });

        Thread t2 = new Thread(()->{
            b1.withdraw(150);
            b1.withdraw(50);
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance : " + b1.balance);
    }
}
