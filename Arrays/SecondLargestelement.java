package Arrays;
import java.util.Scanner;
public class SecondLargestelement{
    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        n = sc.nextInt();
        int a[] = new int[n];
        for(int k=0;k<a.length;k++) {
            a[k] = sc.nextInt();
        }
        int lar;
        int SecLar;
        if (a[0] > a[1]) {
                lar = a[0];
                SecLar = a[1];
        } else {
                lar = a[1];
                SecLar = a[0];
        }
        for(int i=2;i<a.length;i++){
            if(a[i]>lar){
                SecLar = lar;
                lar = a[i];
            }
            else if(a[i]>SecLar){
                SecLar = a[i];
            }
        }
        System.out.println(SecLar);
    }
}
