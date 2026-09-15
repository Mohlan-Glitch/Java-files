package BANKCAP;

public class Factorymethod {
    static Bank createAccount(String value) {
        switch (value.toLowerCase()) {
            case "login":
                return new Loginpage();
            case "signup":
                return new Signuppage();
            default:
                System.out.println("Error, Enter login or signup: " + value);
                return null;
        }
    }
}
