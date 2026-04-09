package BANKCAP;

import java.util.Scanner;

class Loginpage extends Bank {

    void account() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Hey User Enter your account number:");
        long accountNumber = scan.nextLong();
        scan.nextLine();
        System.out.print("Hey User Enter your password:");
        String password = scan.nextLine();
        BankaccDtabase b2 = new BankaccDtabase();
        b2.loadDatabase();
        b2.getData();

        /*
         * if (accountNumber == accountNumber && password == password) {
         * System.out.println("Welcome " + accountName +
         * "What do you want to do today");
         * scan.nextLine();
         * }
         */
        // a1.getData();
        scan.close();
    }
}
