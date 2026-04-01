package BANKCAP;

class Bank {
   int age;
   long NIN;
   String accountName;
   long accountBalance;
   Long accountNumber;
   String password;

   void accountCreator() {
   };

   Bank() {
      this.accountName = "Default";
      this.age = 0;
      this.accountNumber = 0l;
      this.NIN = 0;
      this.accountBalance = 0;
      this.password = "passsword";
   }

   Bank(String name, int age, Long accountnumber, Long NIN, Long accountBalance, String password) {
      this.accountName = name;
      this.age = age;
      this.accountNumber = accountnumber;
      this.NIN = NIN;
      this.accountBalance = accountBalance;
      this.password = password;
   }
}
