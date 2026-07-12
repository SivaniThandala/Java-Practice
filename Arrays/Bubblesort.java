package Arrays;

public class Bubblesort{
    public static void main(String[] args) {
        int[] a = {7, 2, 10, 6, 4,21,0,3};
        int temp;
        int i=0;
        for (i = 0; i < a.length-1; i++) {
            for (int j = 0; j < a.length-1-i; j++) {
                if (a[j] > a[j + 1]) {
                    temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        for (int k = 0; k < a.length; k++) {
            System.out.print(a[k] + ","+ " ");
        }
    }
}
