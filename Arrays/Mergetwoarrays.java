package Arrays;

public class Mergetwoarrays{
    public static void main(String[] args){
        int[] a = {10,20,30,40};
        int[] b = {50,60,70,80,90,100};
        int[] c = new int[a.length+b.length];
        int j;
        for(j=0;j<a.length;j++){
            c[j]=a[j];
            System.out.print(c[j] + " ");
        }
        int k;
        for(k=0;k<b.length;k++){
            c[a.length+k]=b[k];
            System.out.print(c[a.length+k]+ " ");
        }
    }
}
