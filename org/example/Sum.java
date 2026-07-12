package org.example;
import java.util.Scanner;

public class Sum{
    public static void main(String[] args){
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.print("The sum of two values is:");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println(a+b);
        sc.close();
    }
}
