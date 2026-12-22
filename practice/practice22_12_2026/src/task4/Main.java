import java.util.Scanner;

class BankAccount {
    private int balance;
    private static int created = 0;

    BankAccount() {
        this(0);
    }

    BankAccount(int balance) {
        this.balance = balance;
        created++;
    }

    int getBalance() {
        return balance;
    }

    static int getCreated() {
        return created;
    }

    void deposit(int amount) {
        balance += amount;
    }

    boolean withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int d = in.nextInt();
        int x = in.nextInt();
        int y = in.nextInt();

        BankAccount acc1 = new BankAccount(a);
        BankAccount acc2 = new BankAccount(b);
        BankAccount acc3 = new BankAccount();

        acc1.deposit(d);
        boolean res1 = acc1.withdraw(x);
        boolean res2 = acc1.withdraw(y);

        System.out.println(res1 + " " + res2);
        System.out.println(acc1.getBalance() + " " + acc2.getBalance() + " " + acc3.getBalance() + " " + BankAccount.getCreated());
    }
}
