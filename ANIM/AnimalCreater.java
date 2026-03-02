package ANIM;

public  class AnimalCreater {
   static Animal createAnimal(String type) {
        switch (type.toLowerCase()) {
            case "cow":
                return new Cow();
            case "dog":
                return new Dog();
            case "titus":
                return new Titus();
            case "shark":
                return new Shark();
            case "bat":
                return new Bat();
            case "parrot":
                return new Parrot();
            case "owl":
                return new Owl();
            case "whale":
                return new Whale();   
            default:
                System.out.println("Unknown animal type: " + type);
                return null;
        }
    }   
}
