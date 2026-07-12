package Arrays;
import java.util.Scanner;
public class Largest2{
    public static void main(String[] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        a = sc.nextInt();
        int[] b = new int[a];
        int max = 0;
        for(int i=0;i<b.length;i++){
            b[i] = sc.nextInt();
            if(b[i]>max){
                max = b[i];
            }
        }
        System.out.println(max);
    }
}
