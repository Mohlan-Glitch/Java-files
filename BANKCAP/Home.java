package BANKCAP;

import java.util.Scanner;

public class Home {
  public static void main(String[] args) {
    System.out.print(
        "Hey user, HI enter your choice if you would like to create an account or login i.e, Enter Login to login and Signup to craete account:");
    Scanner scan = new Scanner(System.in);
    Bank account = null;
    int a = 1;
    String ab = "olamide";
    while (account == null) {
      a += 1;
      System.out.print("Enter login or signup: ");
      String value = scan.nextLine();
      ab = value;
      account = Factorymethod.createAccount(value);
    }

    System.out.println("Valid input received!" + a);
    Factorymethod.createAccount(ab);
    System.out.println(ab);
    scan.close();
  }
}
