package BANKCAP;

import java.util.Scanner;

public class Home {
  public static void main(String[] args) {
    System.out.print(
        "Hey user, HI enter your choice if you would like to create an account or login i.e, Enter Login to login and Signup to craete account:");
    Scanner scan = new Scanner(System.in);
    Bank account = null;
    String Factstring = "ol";
    while (account == null) {
      System.out.print("Enter login or signup: ");
      String value = scan.nextLine();
      Factstring = value;
      account = Factorymethod.createAccount(value);
    }

    System.out.println("Valid input received!");
    Factorymethod.createAccount(Factstring).accountCreator();
    scan.close();

  }
}
