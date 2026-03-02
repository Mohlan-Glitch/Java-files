package Testingfilesnotprojrct;
import java.util.Scanner;
public class Tester {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.print("Enter number: ");
        int number =  scan.nextInt();
        scan.close();
        if((number%5==0)&&(number%3==0)){
           System.out.print("FizzBuzz");
        }
        else if(number%5==0){
            System.out.println("Fizz");
        }
        else if(number%3==0){
            System.out.println("Buzz");
        }
        else{
            System.out.print(number);
        }
    }
    
}
