
package CTQJ;
import java.util.Scanner;
public class MorgageCalculator {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        Double principal= scan.nextDouble();
        System.out.print("Enter your annual interest rate: "); 
        Double annualInterestRate= scan.nextDouble();
        Double monthlyInterestRate= annualInterestRate/100/12;
    //  float monthlyInterestRate=rateInDecimal/12;
    //    System.out.println("Your monthly interest rate is: " + monthlyInterestRate);
       // float morgagepayment=((principal*monthlyInter1estRate)*Math.pow(1+monthlyInterestRate, loanPeriod*12))/(Math.pow(1+monthlyInterestRate, loanPeriod)/1+monthlyInterestRate-1);
        System.out.print("Enter your loan period(in years) : ");
        byte loanPeriod= scan.nextByte();
        loanPeriod*=12;
        double x=monthlyInterestRate*(Math.pow(1+monthlyInterestRate, loanPeriod));
        double morgagepayment = (principal*x)/(x-1);
        scan.close();
        System.out.println("Your monthly mortgage payment is: $" + morgagepayment);
        
      
    }
}
