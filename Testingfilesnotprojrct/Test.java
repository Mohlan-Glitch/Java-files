package Testingfilesnotprojrct;

public class Test {
    public static void main(String[] args) {
        Animal d = Animalfactory.createAnimal("dog");
        d.sound();
        Animal c = Animalfactory.createAnimal("cat");
        c.sound();
       /*  Animal dog= new Dog();
        Animal cat = new Cat();*/
        System.out.println(Animal.getCount());
    }
    
}