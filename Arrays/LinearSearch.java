package Arrays;

import java.awt.*;

public class LinearSearch {
    public static void main(String[] args){
        int[] a = {10,50,4,31,11,96,44,15,81,1};
        System.out.println(a.length);
        int s = 100;
        int i;
        for(i = 0; i<a.length;i++) {
            if (a[i] == s) {
                System.out.println("The element is found at index : " + i);
                break;
            }
        }
        if(i==a.length){
            System.out.println("Not found");
        }
    }
}
