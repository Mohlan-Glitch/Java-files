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
        // System.out.println(b2.dataBase.size());
        Bank user = b2.dataBase.get(0);
        String value;
        long deposit;
        long withdraw;
        for (int i = 0; i < 9; i++) {
            user = b2.dataBase.get(i);
            if (user.getAccountNumber() == accountNumber && password.equals(user.getPassword())) {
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
                System.out.println("4. Exit/Logout          (type: exit)");
                System.out.println("==================================");
                System.out.print("Enter your choice: ");
                value = scan.nextLine();
                if (value.equalsIgnoreCase("deposit")) {
                    System.out.print("How much are you depositing:");
                    deposit = scan.nextLong();
                    user.depositMoney(deposit);
                } else if (value.equalsIgnoreCase("withdraw")) {
                    System.out.print("How much are you withdrawing:");
                    withdraw = scan.nextLong();
                    user.withdrawMoney(withdraw);
                    System.out.print("Withdrawal successfull, your current balanace is :");
                    System.out.print(user.getAccountBalance());
                } else if (value.equalsIgnoreCase("check")) {
                    user.getAccountBalance();
                } else if (value.equalsIgnoreCase("Exit")) {
                    break;
                }
            } else {
                System.out.println("Account cant be found");
            }
        }
        scan.close();
    }
}
