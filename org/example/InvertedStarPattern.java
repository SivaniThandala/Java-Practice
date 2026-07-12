package org.example;
import java.util.Scanner;
public class InvertedStarPattern{
    public static void main(String[] args){
        int a;
        int i,j,k;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        for(i=1;i<=a;i++){
            for(k=1;k<=i;k++) {
                System.out.print(" ");
            }
                for (j = a; j >= i; j--) {
                    System.out.print("*");
            }
            System.out.println();
        }
    }
}
