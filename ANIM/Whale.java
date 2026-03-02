package ANIM;

public class Whale extends Aquatic {
    @Override
    void sound() {
        System.out.println("The whale sings.");
    }
    @Override
    int getValue() {
        return 100;
    }
}
