package CTQJ;

public class Cow extends Land {
    @Override
    void sound() {
        System.out.println("The cow moos.");
    }
    @Override
 int getValue() {
        return 20;
    }   
}
