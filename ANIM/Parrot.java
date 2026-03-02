package ANIM;

public class Parrot extends Fly {
    @Override
    void sound() {
        System.out.println("The parrot squawks.");
    }
    @Override
    int getValue() {
        return 17;
    }
}
