package Arrays;
import java.awt.*;
import java.util.Scanner;
public class SumOfarray{
    public static void main(String[] args){
       int a;
       int sum = 0;
       Scanner sc = new Scanner(System.in);
       a = sc.nextInt();
       int[] b = new int[a];
       for(int i = 0; i<b.length; i++){
           b[i] = sc.nextInt();
       }
       for(int j = 0; j<b.length;j++){
           sum = sum + b[j];
       }
       System.out.println(sum);
    }
}
