package Testingfilesnotprojrct;
import java.text.NumberFormat;
import java.util.*;
public class File {
   static byte add(byte a,byte b){
        return (byte)(a+b);
    }
 public static void main(String[] args) {
   NumberFormat currency = NumberFormat.getCurrencyInstance();
    System.out.println(currency.format(1234567.891));
    byte x= 10;
    int viewCount =1_000_000;
    byte a= 22;
    byte b= 10;
    byte c= add(a,b);
   byte cu= (byte)(a+b+c+x);
   System.out.println(cu);
    Date date = new Date();
    int [][] numbers = {{1,6,3,2,5},{9,7,5,1,8}};
    int [] value = new int[5];
    value[0] = 3;
    value[1] = 9;
    value[2] = 1;
    value[3] = 0;
    value[4] = 1;
    System.out.println(value[0]);
    System.out.println(Arrays.toString(value));
    Arrays.sort(value);
    System.out.println(Arrays.toString(value));
    System.out.println(Arrays.deepToString(numbers));
    String name= "Mosh";
    System.out.println(name);
   /*  System.out.println(name.indexOf("Mo")); 
    System.out.println(name.replace("Mo", "Jo"));
    System.out.println(name);*/
    System.out.println(numbers.length);
    for(int i=0;i<numbers.length;i++){
        for(int j=0;j<numbers[i].length;j++){
            System.out.print(numbers[i][j]+" ");
        }}
    System.out.println(numbers[ 0][0]);
    System.out.println(date);
    double g = 10.5;
    int f = (int)g; 
    System.out.println(f);
    String numbe = "123";
    int y= Integer.parseInt(numbe);
    double rand = Math.random()*100;
    System.out.println(rand);
    rand = Math.round(rand);
    System.out.println(rand);
    int randInt = (int)rand;
    System.out.println(randInt);
    System.out.println(rand);
    System.out.println(y + " " + g);
  //   System.out.println("hello \"mosh\" + \\you^re\\ \n wel\tcome"); 
   // date.getTime();
    System.out.println(date.getTime()); 
    System.out.println(viewCount);
    double price = 10/3;
    System.out.println(price);
     price = (double)10/3;
    //System.out.println(date); 
 }
}
