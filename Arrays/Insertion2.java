package Arrays;

public class Insertion2{
    public static void main(String[] args){
        int[] a = {10,5,43,7,1,6,9};
        for(int i=1;i<a.length;i++){
            int curr = a[i];
            int prev = i-1;
            while(prev>=0 && a[prev]>curr){
                a[prev+1] = a[prev];
                prev--;
            }
            a[prev+1] = curr;
        }
        for(int k=0;k<a.length;k++){
            System.out.print(a[k]+" ");
        }
    }
}
