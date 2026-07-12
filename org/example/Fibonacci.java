package org.example;
import java.util.Scanner;
public class Fibonacci{
    public static void main(String[] args){
        int i,a;
        int first =0;
        int second = 1;
        int next=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        a = sc.nextInt();
        while(next<=a){
            System.out.print(next + " ");
            first = second;
            second = next;
            next = first + second;
        }
        sc.close();
    }
}
