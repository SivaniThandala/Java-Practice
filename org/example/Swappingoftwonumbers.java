package org.example;
import java.util.Scanner;
public class Swappingoftwonumbers{
    public static void main(String[] args){
        int a, b, temp;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("before swapping the numbers are:"+ a + " " + b);
        temp = a;
        a = b;
        b = temp;
        System.out.println("after swapping two numbers are:"+ a + " " + b);
        sc.close();
    }
}
