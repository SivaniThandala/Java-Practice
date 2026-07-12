package Arrays;
import java.util.Scanner;
public class Bootstrapping {
    public static void main(String[] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("size: ");
        a = sc.nextInt();
        int[] b=new int[a];
        for(int i=0;i<b.length;i++){
            b[i]=sc.nextInt();
        }
        System.out.print("after swapping the array is: ");
        int first = 0;
        int last = b.length-1;
        while(first<last){
            int temp = b[first];
            b[first] = b[last];
            b[last] = temp;
            first++;
            last--;
        }
        for(int j=0;j<b.length;j++){
            System.out.print(b[j]+" ");
        }
    }
}
