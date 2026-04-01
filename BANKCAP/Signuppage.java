package BANKCAP;

import java.util.ArrayList;
import java.util.Scanner;

public class Signuppage extends Bank {
    static Long accountNumber;
    static int age;
    static long NIN;
    static String accountName;
    static long accountBalance;

    void accountCreator() {
        Scanner scan = new Scanner(System.in);
        System.out.print("What is your name:");
        accountName = scan.nextLine();
        System.out.print("Enter your NIN:");
        NIN = scan.nextLong();
        System.out.print("Enter your current age:");
        age = scan.nextInt();
        accountNumber = (Math.round(Math.random() * 11_000_000_000l));
        while (true) {
            if (accountName.isBlank() || accountName.matches(".*\\d.*")) {
                System.out.print("Enter Name again:");
                accountName = scan.nextLine();
            } else {
                break;
            }
        }
        scan.close();
        System.out.println("Hello " + accountName + " here is your account number:" + accountNumber);
        ArrayList<Bank> dataBase = new ArrayList<>();
        dataBase.add(new Bank(accountName, age, accountNumber, NIN, accountBalance, password));
    }
}
