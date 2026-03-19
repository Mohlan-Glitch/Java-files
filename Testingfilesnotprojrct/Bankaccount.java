package Testingfilesnotprojrct;
import java.util.Scanner;
public class Bankaccount {
    Long accountNumber;
    int age;
    long NIN;
    String accountName;
    long accountBalance;  
    long depositMoney(long deposit){
        accountBalance+=deposit;
        return deposit;
    }
    long withdrawMoney(long withdraw){
        accountBalance-=withdraw;
        return withdraw;
    }
     void getBalance(){
        System.out.print("The balance is:" + accountBalance);
    }
       public static void main(String [] args){
       Bankaccount acc= new Bankaccount();
        Scanner scan= new Scanner(System.in);
        System.out.print("MENU \n Enter 1 to create account: \n Enter 2 to deposit:\n Enter 3 to withdraw:\n Enter 4 to Show all accounts:\n Exit\n");
        int menuChoice= scan.nextInt();
        scan.nextLine();
        switch(menuChoice){
            case 1:   
            {    // Bankaccount acc= new Bankaccount();
                  System.out.print("What is your name:");           
                    String name = acc.accountName=scan.nextLine();
                    acc.accountNumber= (Math.round(Math.random()*11_000_000_000l));
                     while(true){
                        if(name.isBlank() || name.matches(".*\\d.*")){
                            System.out.print("Enter Name again:");
                            name=scan.nextLine();      
                            }  
                            else{
                                break;
                            }                   
                        }
                   break; }
                    case 2:
                        {
                            System.out.println("which account are you deositing too(Enter account number):");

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
        acc.depositMoney(deposit);
        acc.getBalance();
        scan.close();
       }
}
