package Testingfilesnotprojrct;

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
        // System.out.println(b2.dataBase.size());
        Bank user = b2.dataBase.get(0);
        String value;
        long deposit;
        long withdraw;
        int i = 0;
        int a = 0;
        while (i < 9) {
            user = b2.dataBase.get(i);
            if (user.getAccountNumber() == accountNumber && password.equals(user.getPassword())) {
                a++;
                System.out.println("Account found \n Welcome ");
                System.out.println(user.getName());
                System.out.println("==================================");
                System.out.println("        BANK MENU SYSTEM          ");
                System.out.println("==================================");
                System.out.println("What would you like to do today?");
                System.out.println();
                System.out.println("1. Deposit Money        (type: deposit)");
                System.out.println("2. Withdraw Money       (type: withdraw)");
                System.out.println("3. Check Balance        (type: check)");
                System.out.println("4. Return to Menu       (type: menu)");
                System.out.println("==================================");
                System.out.print("Enter your choice: ");
                value = scan.nextLine();
                if ((value.equalsIgnoreCase("deposit")) || (value.equalsIgnoreCase("1"))) {
                    System.out.print("How much are you depositing:");
                    deposit = scan.nextLong();
                    user.depositMoney(deposit);
                } else if ((value.equalsIgnoreCase("withdraw")) || (value.equalsIgnoreCase("2"))) {
                    System.out.print("How much are you withdrawing:");
                    withdraw = scan.nextLong();
                    user.withdrawMoney(withdraw);
                    System.out.print("Withdrawal successfull, your current balanace is :");
                    System.out.print(user.getAccountBalance());
                } else if ((value.equalsIgnoreCase("check")) || (value.equalsIgnoreCase("3"))) {
                    System.out.println(user.getAccountBalance());
                } else if ((value.equalsIgnoreCase("Menu")) || (value.equalsIgnoreCase("4"))) {

                    System.out.println("Account found \n Welcome ");
                    System.out.println(user.getName());
                    System.out.println("==================================");
                    System.out.println("        BANK MENU SYSTEM          ");
                    System.out.println("==================================");
                    System.out.println("What would you like to do today?");
                    System.out.println();
                    System.out.println("1. Deposit Money        (type: deposit)");
                    System.out.println("2. Withdraw Money       (type: withdraw)");
                    System.out.println("3. Check Balance        (type: check)");
                    System.out.println("4. Return to Menu       (type: menu)");
                    System.out.println("==================================");
                    System.out.print("Enter your choice: ");
                    value = scan.nextLine();
                    if ((value.equalsIgnoreCase("deposit")) || (value.equalsIgnoreCase("1"))) {
                        System.out.print("How much are you depositing:");
                        deposit = scan.nextLong();
                        user.depositMoney(deposit);
                    } else if ((value.equalsIgnoreCase("withdraw")) || (value.equalsIgnoreCase("2"))) {
                        System.out.print("How much are you withdrawing:");
                        withdraw = scan.nextLong();
                        user.withdrawMoney(withdraw);
                        System.out.print("Withdrawal successfull, your current balanace is :");
                        System.out.print(user.getAccountBalance());
                    } else if ((value.equalsIgnoreCase("check")) || (value.equalsIgnoreCase("3"))) {
                        System.out.println(user.getAccountBalance());
                    } else if ((value.equalsIgnoreCase("Menu")) || (value.equalsIgnoreCase("4"))) {

                    }
                }
            }
            i++;
        }
        if (a == 0) {
            System.out.println("Account cant be found");
        }
        scan.close();
    }
}
