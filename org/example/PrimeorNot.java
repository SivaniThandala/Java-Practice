package org.example;
import java.util.Scanner;
public class PrimeorNot{
    public static void main(String[] args) {
        int i=0;
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        a = sc.nextInt();
        if(a<=1){
            System.out.println("Not a prime number");
        }
        else {
            for (i = 2; i <= a - 1; i++) {
                if (a % i == 0) {
                    System.out.println("not a prime number");
                    break;
                }
            }
            if (i == a) {
                System.out.println("Prime number");
            }
        }
        sc.close();
    }
}