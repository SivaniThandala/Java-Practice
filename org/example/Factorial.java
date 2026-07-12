package org.example;
import java.util.Scanner;
public class Factorial{
    public static void main(String[] args){
        int n;
        int factorial=1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        n = sc.nextInt();
        while(n>0){
            factorial = n*factorial;
            n--;
        }
        System.out.print(factorial);
        sc.close();
    }
}
