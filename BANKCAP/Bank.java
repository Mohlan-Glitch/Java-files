package BANKCAP;

class Bank {
   int age;
   long NIN;
   String accountName;
   long accountBalance;
   Long accountNumber;
   String password;

   void account() {
   }

   Bank() {
      this.accountName = "Default";
      this.age = 0;
      this.accountNumber = 0l;
      this.NIN = 0;
      this.accountBalance = 0;
      this.password = "passsword";
   }

   Bank(String name, int age, Long accountnumber, Long NIN, long accountBalance, String password) {
      this.accountName = name;
      this.age = age;
      this.accountNumber = accountnumber;
      this.NIN = NIN;
      this.accountBalance = accountBalance;
      this.password = password;
   }

   void getData() {
      System.out.println("\n--- Account Details ---");
      System.out.println("Name: " + accountName);
      System.out.println("Age: " + age);
      System.out.println("Account Number: " + accountNumber);
      System.out.println("NIN: " + NIN);
      System.out.println("Account Balance: ₦" + accountBalance);
      System.out.println("------------------------\n");
   }

   void printName() {
      System.out.println(accountName);
   }

   void printAge() {
      System.out.println(age);
   }

   void printAccountNumber() {
      System.out.println(accountNumber);
   }

   void printNIN() {
      System.out.println(NIN);
   }

   void printAccountBalance() {
      System.out.println(accountBalance);
   }

   void printPassword() {
      System.out.println(password);

   }

   String getName() {
      return accountName;
   }

   int getAge() {
      return age;
   }

   long getAccountNumber() {
      return accountNumber;
   }

   long getNIN() {
      return NIN;
   }

   double getAccountBalance() {
      return accountBalance;
   }

   String getPassword() {
      return password;
   }

   long depositMoney(long deposit) {
      accountBalance += deposit;
      return accountBalance;
   }

   long withdrawMoney(long withdraw) {
      accountBalance -= withdraw;
      return accountBalance;
   }
}