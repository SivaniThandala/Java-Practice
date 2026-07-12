package org.example;
import java.util.Scanner;
public class PatternStar{
    public static void main(String[] args) {
        int i,j,a;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the input: ");
        a = sc.nextInt();
        for(i=1;i<=a;i++) {
            for (j = 1; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
