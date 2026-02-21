package CTQJ;

public class Dog extends Land{
    @Override
    void sound() {
        System.out.println("The dog barks.");
    }
    @Override
int getValue() {
        return 10;
    }
}
