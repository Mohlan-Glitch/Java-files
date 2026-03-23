package Testingfilesnotprojrct;

public class Liccemall {
 public static void main(String[] args) {
    add(1, 2, 3, 4,5,6,7,8,9);
 }   
static void add(int... numbers){
   int sum=0;
for(int i=0; i<numbers.length; i++){
    sum= numbers[i];
   sum+=sum;
}
System.out.println(sum);
}
}