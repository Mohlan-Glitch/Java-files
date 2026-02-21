package CTQJ;
public class Test{
public static void main(String[] args) {
    String [] animals = {"cow", "owl", "parrot", "titus", "shark", "whale", "bat", "dog"};
     for(int i=0; i<animals.length; i++){
      int randValue = (int) (Math.round(Math.random()*7));  
      String a= animals[randValue];
        System.out.println(a);
       AnimalCreater.createAnimal(a).sound();
       System.out.println(AnimalCreater.createAnimal(a).getValue() + " is the value of the " + a);
     try {
            Thread.sleep(2000); // 1000 milliseconds = 1 second
            System.out.println("the next animal will be shown in 2 second");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } 
    }
    }
}