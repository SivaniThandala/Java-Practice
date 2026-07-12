package Arrays;
import java.util.Scanner;
public class Inputandprintarrays{
    public static void main(String[] args){
        int n;
        Scanner ab = new Scanner(System.in);
        System.out.print("Enter the size:");
        n = ab.nextInt();
        int[] arr = new int[n];
        for(int i =0 ; i<arr.length;i++){
            arr[i] = ab.nextInt();
        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j] + " ");
        }
    }
}
