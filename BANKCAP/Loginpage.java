package BANKCAP;

import java.util.Scanner;

class Loginpage extends Bank {
    int age;
    long NIN;
    String accountName;
    long accountBalance;

    @Override
    void accountCreator() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Hey User Enter your account number");
        long accountNumber = scan.nextLong();
        System.out.print("Hey User Enter your password");
        long password = scan.nextLong();
        scan.close();
    }
}
