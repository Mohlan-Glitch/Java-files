package Testingfilesnotprojrct;

public class UsernameContainDigitTester {
     public static void main(String[] args) {
        String username = "Player123";
boolean hasDigit = username.chars().anyMatch(Character::isDigit);

if (hasDigit) {
    System.out.println("Username contains a number!");
}
     }
}
