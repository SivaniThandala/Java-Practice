package org.example;
import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        int a,b;
        String op;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        a = sc.nextInt();
        System.out.print("Enter the second number: ");
        b = sc.nextInt();
        System.out.print("Enter the operator:");
        op = sc.next();
        switch (op){
            case "+" :
                System.out.print(a+b);
                break;
            case "-" :
                System.out.print(a-b);
                break;
            case "*":
                System.out.print(a*b);
                break;
            case  "%":
                System.out.print(a%b);
                break;
        }
    }
}
