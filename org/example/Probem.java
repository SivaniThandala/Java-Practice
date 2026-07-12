package org.example;
import java.util.Scanner;
public class Probem{
    public static void main(String[] args){
        int a;
        double b;
        String c;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextDouble();
        c = sc.nextLine();
        System.out.println("String: Welcome to Hacker rank's java tutorial" + c);
        System.out.println("Double: " + b);
        System.out.println("Int: " + a);
        sc.close();
    }
}
