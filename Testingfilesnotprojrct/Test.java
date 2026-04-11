package Testingfilesnotprojrct;

public class Test {
    static int balance = 10;

    public static void main(String[] args) {
        reduceBalance(5);
        System.out.println("Current balance:" + balance);
        increaseBalance(10);
        System.out.println("Current balance:" + balance);
    }

    static int reduceBalance(int value) {
        balance -= value;
        return balance;
    }

    static int increaseBalance(int value) {
        balance += value;
        return balance;
    }
}
