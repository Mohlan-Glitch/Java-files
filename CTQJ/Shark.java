package CTQJ;

public class Shark extends Aquatic {
    @Override
    void sound() {
        System.out.println("The shark makes a silent sound.");
    }
    
    @Override
    int getValue() {
        return 50;
    }   
}