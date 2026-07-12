package Arrays;
import java.util.Scanner;
public class BinarySearch{
    public static void main(String[] args){
        int a;
        int k = 50;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        a = sc.nextInt();
        int[] arr = new int[a];
        for(int i=0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        for(int j =0;j<arr.length;j++){
            int low = 0;
            int high = arr.length-1;
            int mid = (low+high)/2;
                if(k==arr[mid]){
                    System.out.println("The element is found at index :"+mid);
                    break;
                }
                else if(k<=arr[mid]){
                    high = mid-1;
                    System.out.println("The element is found at index :"+mid);
                    break;
                }
                else if(k>=arr[mid]){
                    low = mid+1;
                    System.out.println("The element is found at index :"+mid);
                    break;
                }
                else{
                    System.out.println("element not found");
                }
            }
    }
}
