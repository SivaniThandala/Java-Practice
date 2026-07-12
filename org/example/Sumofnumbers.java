package org.example;
import java.util.Scanner;
public class Sumofnumbers{
    public static void main(String[] args){
        int a;
        int sum = 0;
        int digit;
        Scanner cd = new Scanner(System.in);
        System.out.print("Enter the number: ");
        a = cd.nextInt();
        while(a>0){
            digit = a%10;
            sum = sum+digit;
            a = a/10;
        }
        System.out.println(sum);
    }
}
