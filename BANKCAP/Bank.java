package BANKCAP;

class Bank {
   int age;
   long NIN;
   String accountName;
   long accountBalance;
   Long accountNumber;

   void accountCreator() {
   };

   Bank() {
      this.accountName = "Default";
      this.age = 0;
      this.accountNumber = 0l;
   }

   Bank(String name, int ag1e, Long accountnumber) {
      this.accountName = name;
      this.age = ag1e;
      this.accountNumber = accountnumber;
   }
}
