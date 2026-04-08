package BANKCAP;

import java.util.ArrayList;
import java.util.Scanner;

public class Signuppage extends Bank {

    void accountCreator() {
        Scanner scan = new Scanner(System.in);
        System.out.print("What is your name:");
        accountName = scan.nextLine();
        System.out.print("Enter your NIN:");
        NIN = scan.nextLong();
        System.out.print("Enter your current age:");
        age = scan.nextInt();
        System.out.print("Hi " + accountName + " please enter your preferred password:");
        password = scan.nextLine();
        accountNumber = (Math.round(Math.random() * 11_000_000_000l));
        while (true) {
            if (accountName.isBlank() || accountName.matches(".*\\d.*")) {
                System.out.print("Enter Name again:");
                accountName = scan.nextLine();
                if (password.isBlank() || password.isEmpty())
                    System.out.println("invalid password, Try enterring atleast a value");
            } else {
                break;
            }
        }
        scan.close();
        accountBalance = 0.0;
        // System.out.println("Hello " + accountName + " here is your account number:" +
        // accountNumber);
        ArrayList<Bank> dataBase = new ArrayList<>();
        dataBase.add(new Bank(accountName, age, accountNumber, NIN, accountBalance, password));
        System.out.println(dataBase);
    }
}
