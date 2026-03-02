
package Testingfilesnotprojrct;
import java.util.Scanner;
public class MorgageCalculator {
    public static void main(String[] args) {
        final byte monthinayear=12;
        final byte percentage = 100;
        Scanner scan= new Scanner(System.in);
        System.out.print("What is the principal");
        Double principal= scan.nextDouble();
        System.out.print("Enter your annual interest rate: "); 
        System.out.print("What is wrong");
        Double annualInterestRate= scan.nextDouble();
        Double monthlyInterestRate= annualInterestRate/percentage/monthinayear;
    //  float monthlyInterestRate=rateInDecimal/12;
    //    System.out.println("Your monthly interest rate is: " + monthlyInterestRate);
       // float morgagepayment=((principal*monthlyInter1estRate)*Math.pow(1+monthlyInterestRate, loanPeriod*12))/(Math.pow(1+monthlyInterestRate, loanPeriod)/1+monthlyInterestRate-1);
        System.out.print("Enter your loan period(in years) : ");
        int loanPeriod= scan.nextInt();
        loanPeriod*=12;
        double x=(Math.pow(1+monthlyInterestRate, loanPeriod));
        double mortgagepayment = (principal)*(monthlyInterestRate*x)/(x-1);
        scan.close();
        System.out.println("Your monthly mortgage payment is: $" + mortgagepayment);      
    }
}
