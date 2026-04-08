package BANKCAP;

class Bank {
   int age;
   long NIN;
   String accountName;
   double accountBalance;
   Long accountNumber;
   String password;

   void accountCreator() {
   }

   Bank() {
      this.accountName = "Default";
      this.age = 0;
      this.accountNumber = 0l;
      this.NIN = 0;
      this.accountBalance = 0;
      this.password = "passsword";
   }

   Bank(String name, int age, Long accountnumber, Long NIN, double accountBalance, String password) {
      this.accountName = name;
      this.age = age;
      this.accountNumber = accountnumber;
      this.NIN = NIN;
      this.accountBalance = accountBalance;
      this.password = password;
   }

   void getData() {
      System.out.print("Hello, User here are your data \n Account name: " + accountName + "\n User Age:" + age
            + "\n User Account Number:" + accountNumber + "NIN:" + NIN + "Account Balance:" + accountBalance
            + "\nPassword:" + password);
   }
}
