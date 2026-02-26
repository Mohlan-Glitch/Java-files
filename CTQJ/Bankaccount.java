package CTQJ;
import java.util.Scanner;
public class Bankaccount {
   static Long accountNumber;
   static int age;
   static long NIN;
   static String accountName;
   static long accountBalance;  
  static  long depositMoney(long deposit){
        accountBalance+=deposit;
        return deposit;
    }
    long withdrawMoney(long withdraw){
        accountBalance-=withdraw;
        return withdraw;
    }
    static void getBalance(){
        System.out.print("The balance is:" + accountBalance);
    }
       public static void main(String [] args){
        Scanner scan= new Scanner(System.in);
        System.out.print("MENU \n Enter 1 to create account: \n Enter 2 to deposit:\n Enter 3 to withdraw:\n Enter 4 to Show all accounts:\n Exit\n");
        int menuChoice= scan.nextInt();
        switch(menuChoice){
            case 1:
                { 
                    System.out.println("What is your name:");
                    accountName=scan.nextLine();
                    accountNumber= (Math.round(Math.random()*9));
                    for(int i=0; i<11; i++){
                        String a= ;
                    }


                }
        }
        long deposit=0;
         System.out.print("How much are you depositing:");
         deposit = scan.nextLong();
        while(true){
        if(deposit<=0){
            System.out.print("Invalid amount, Enter a value above zero:");
            deposit = scan.nextLong();
        }
        else{ break;}
             }      
        depositMoney(deposit);
        getBalance();
        scan.close();
       }
}
