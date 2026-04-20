package Testingfilesnotprojrct;

public class Test {
    static int balance = 10;

    public static void main(String[] args) {
        reduceBalance(5);
        System.out.println("Current balance:" + balance);
        increaseBalance(10);
        System.out.println("Current balance:" + balance);
        int i = 0;
        String a = "ab";
        String b = "ba";
        String c = "ab";
        while (i < 8) {
            System.out.println("I am a boy:" + i);
            if (a.equalsIgnoreCase(b)) {
                System.out.println("A and B are the same");
            } else if (a.equalsIgnoreCase(c)) {
                System.out.println("A and C are the same");
            }
            i++;
        }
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
