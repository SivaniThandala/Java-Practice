package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        int a,b;
        Scanner in = new Scanner(System.in);
        System.out.print("The sum of two values is:");
        a = in.nextInt();
        b = in.nextInt();
        System.out.println(a+b);
        in.close();
    }
}