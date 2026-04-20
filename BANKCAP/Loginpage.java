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
        int i = 0;
        int a = 0;
        Methods meth = new Methods();
        while (i < 9) {
            user = b2.dataBase.get(i);
            if (user.getAccountNumber() == accountNumber && password.equals(user.getPassword())) {
                a++;
                meth.menu();
            }
            i++;
        }
        if (a == 0) {
            System.out.println("Account cant be found");
        }
        scan.close();
    }
}
