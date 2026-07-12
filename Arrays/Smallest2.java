package Arrays;
import java.util.Scanner;
public class Smallest2{
    public static void main(String[] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter: ");
        a = sc.nextInt();
        int[] b = new int[a];
        for(int i=0;i<b.length;i++) {
            b[i] = sc.nextInt();
        }
        int min = b[0];
        for(int j =0;j<b.length;j++){
            if(b[j]<min){
                min = b[j];
            }
        }
        System.out.println(min);
    }
}
