package Arrays;

public class Checkarrayissortedornot{
    public static void main(String[] args){
        int[] a = {10,30,40,50,55,65,72,35};
        for(int i=0;i<a.length-1;i++){
            if(a[i]>a[i+1]){
                System.out.println("The array is not in sorted order");
                return;
            }
        }
        System.out.println("The array is in sorted order");
    }
}
