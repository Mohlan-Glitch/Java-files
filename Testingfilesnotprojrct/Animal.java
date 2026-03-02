package Testingfilesnotprojrct;
public abstract class Animal {
     static int count = 0;
    Animal(){
        count++;
        System.out.println("Animal constructor called" + count);
    }
    static int getCount(){
        return count;
    }
    abstract void sound();
}

