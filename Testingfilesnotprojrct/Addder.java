package Testingfilesnotprojrct;

public class Addder {
    static int counter=0;
     Addder(){
        counter++;
    }
     int add(int a, int b){
    return a+b;
     }
     static int getCount(){
        return counter;
     }
    public static void main(String[] args) {
        Addder ad= new Addder();
        ad.add(1, 2);
        
        System.out.println(ad.add(1,2));
        System.out.println("Counter:"+ad.getCount());
    }
}
