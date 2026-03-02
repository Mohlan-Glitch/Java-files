package ANIM;

public class Bat extends Fly{
    @Override
    void sound() {
        System.out.println("The bat screeches.");
    }
    @Override
    int getValue() {
        return 40;
    }   
}
