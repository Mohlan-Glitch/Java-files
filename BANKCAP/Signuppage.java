package BANKCAP;
    import java.util.Scanner;
        public class Signuppage extends Bank {
            static Long accountNumber;
            static int age;
            static long NIN;
            static String accountName;
            static long accountBalance; 
            void accountCreator(){
                Scanner scan= new Scanner(System.in);
              System.out.print("What is your name:");
                    accountName=scan.nextLine();
              System.out.println("Enter your NIN");
              NIN=scan.nextLong();
              System.out.println("Enter your current age");
              age=scan.nextInt();
                     while(true){
                        if(accountName.isBlank() || accountName.matches(".*\\d.*")){
                            System.out.print("Enter Name again:");
                            accountName=scan.nextLine();      
                            }  else{
                                break;
                            }
}
}
        }
