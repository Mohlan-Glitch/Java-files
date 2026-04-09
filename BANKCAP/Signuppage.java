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
        scan.nextLine();
        password = scan.nextLine();
        accountNumber = (Math.round(Math.random() * 11_000_000_000l));
        while (true) {
            if (accountName.isBlank()
                    || accountName.matches(".*\\d.*") && (password.isBlank() || (password.isEmpty()))) {
                System.out.print("Enter Name again or password again:");
                accountName = scan.nextLine();
            } else {
                break;
            }
        }
        scan.close();
        accountBalance = 0.0;
        // System.out.println("Hello " + accountName + " here is your account number:" +
        // accountNumber);
        ArrayList<Bank> dataBase = new ArrayList<>();
        Bank a1 = new Bank(accountName, age, accountNumber, NIN, accountBalance, password);
        dataBase.add(a1);
        getData();
    }
}
