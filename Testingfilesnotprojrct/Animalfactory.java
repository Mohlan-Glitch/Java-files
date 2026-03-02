package Testingfilesnotprojrct;

public class Animalfactory {
    public static Animal createAnimal(String type){
        if(type.equalsIgnoreCase("dog")){
            return new Dog();
        }
        else if(type.equalsIgnoreCase("cat")){
            return new Cat();
        }
        else{
            return null;
        }
    } 
}
