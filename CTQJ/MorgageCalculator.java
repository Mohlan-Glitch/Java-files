
package CTQJ;
import java.util.Scanner;
public class MorgageCalculator {
    public static void main(String[] args) {
        final byte monthinayear=12;
        final byte percentage = 100;
        double principal=0.0;
        double annualInterestRate=0.0;
        int loanPeriod =0;
        Scanner scan= new Scanner(System.in);
<<<<<<< Updated upstream
<<<<<<< Updated upstream
        System.out.print("Wh is the principal");
        Double principal= scan.nextDouble();
        System.out.print("Enter your annual interest rate: "); 
        Double annualInterestRate= scan.nextDouble();
=======
=======
>>>>>>> Stashed changes
     while(true){  
         System.out.print("Principal(Enter a value between $1000 to $1000000:");
        principal= scan.nextDouble();
        if((principal<1000) || (principal>1000000)){
            System.out.println("Enter a value between $1000 to $1000000");
     }
     else{ break;}
    } 
      while(true){ 
         System.out.print("Enter your annual interest rate: "); 
         annualInterestRate= scan.nextDouble();
        if((annualInterestRate<1)||(annualInterestRate>=30)){
            System.out.println("Enter a value between 1-30");}
        else{ 
            break;}
        }
<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes
        Double monthlyInterestRate= annualInterestRate/percentage/monthinayear;
        while (true) {
            System.out.print("Enter your loan period(in years) : ");
            loanPeriod= scan.nextInt();
            if(loanPeriod<=0){
            System.out.println("Error you have to have a loan period above 0 years");}
        else{
            loanPeriod*=12;
            break;}
        }
        double x=(Math.pow(1+monthlyInterestRate, loanPeriod));
        double mortgagepayment = (principal)*(monthlyInterestRate*x)/(x-1);
        scan.close();
        System.out.println("Your monthly mortgage payment is: $" + mortgagepayment);      
    }
}
