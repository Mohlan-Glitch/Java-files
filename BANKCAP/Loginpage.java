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
        for (int i = 0; i < 8; i++) {
            user = b2.dataBase.get(i);
            if (user.getAccountNumber() == accountNumber && password.equals(user.getPassword())) {
                System.out.println("Account found \n Welcome ");
                user.getData();
                break;
            } else {
                System.out.println("Account cant be found");
            }
        }
        scan.close();
    }
}
