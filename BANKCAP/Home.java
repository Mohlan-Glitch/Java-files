package BANKCAP;

public class Home {
    public static void main(String[] args) {
        System.out.println("Hey user, HI enter your choice if you would like to create an account ot login i.e, Enter Login to login and Signup to craete account");
        String a= "signup";
       Factorymethod.createAccount(a).accountCreator(); 
    }
}
