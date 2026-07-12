package org.example;
import java.util.Scanner;
public class multiplication{
    public static void main(String[] args){
        int a,b;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.print("The multiplication of two numbers is:" + a*b);
        sc.close();
    }
}