package BANKCAP;
import java.util.Scanner;
public class Home {
    public static void main(String[] args) {
        System.out.println("Hey user, HI enter your choice if you would like to create an account or login i.e, Enter Login to login and Signup to craete account");
        Scanner scan= new Scanner(System.in);
        String a= scan.nextLine();
      /*  try {
         String a= scan.nextLine();
       } catch (Exception e) {
        System.out.println("You have inputted a number");
       }*/
       Factorymethod.createAccount(a).accountCreator(); 
       scan.close();
    }
}
