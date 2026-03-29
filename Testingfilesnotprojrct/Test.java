package Testingfilesnotprojrct;

public class Test {
    public static void main(String[] args) {
      /* Animal d = Animalfactory.createAnimal("dog");
        d.sound();
        Animal c = Animalfactory.createAnimal("cat");
        c.sound();
       /*  Animal dog= new Dog();
        Animal cat = new Cat();
        System.out.println(Animal.getCount()); */ 
        int [][] arr = new int[2][2];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
               arr[i][j]= (int) (Math.round(Math.random()*10));
            }
        }
        for(int a=0; a<arr.length; a++){
            for(int u=0; u<arr[a].length; u++){
               System.out.print(arr[a][u]);
            }
    }
    
}
}