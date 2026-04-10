package BANKCAP;

import java.util.ArrayList;

public class BankaccDtabase extends Bank {
    ArrayList<Bank> dataBase = new ArrayList<>();

    void loadDatabase() {
        Bank a1 = new Bank("Samuel Okafor", 23, 90123456789L, 11223344556L, 1845075l, "samuel@2026");
        Bank a2 = new Bank("Azalee", 20, 12345678901l, 98765432101l, 1500050l, "pass123");
        Bank a3 = new Bank("Deborah", 19, 23456789012L, 87654321012l, 2200075l, "debby456");
        Bank a4 = new Bank("Michael", 25, 34567890123L, 76543210987l, 500000l, "mike789");
        Bank a5 = new Bank("Chioma", 22, 45678901234L, 65432109876l, 3050010l, "chioma321");
        Bank a6 = new Bank("Ibrahim", 28, 56789012345L, 54321098765l, 12000000l, "ibrahim007");
        Bank a7 = new Bank("Tunde", 24, 67890123456L, 43210987654l, 750025l, "tunde999");
        Bank a8 = new Bank("Aisha", 21, 78901234567L, 32109876543l, 980080l, "aisha111");
        Bank aDmin = new Bank("Salami Shina Damilola", 20, 9072365287L, 61790863239L, 1_000_000_000_000l,
                "$$%$$1101Ab");
        dataBase.add(a1);
        dataBase.add(a2);
        dataBase.add(a3);
        dataBase.add(a4);
        dataBase.add(a5);
        dataBase.add(a6);
        dataBase.add(a7);
        dataBase.add(a8);
        dataBase.add(aDmin);
    }
}