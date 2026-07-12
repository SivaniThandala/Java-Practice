package Arrays;

public class Duplicate{
    public static void main(String[] arrgs){
        int[] a = {10,2,30,10,30,5,6};
        int duplicate = 0;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++) {
                if (a[i] == a[j]) {
                    duplicate++;
                    System.out.println(a[i]);
                }
            }
        }
    }
}
