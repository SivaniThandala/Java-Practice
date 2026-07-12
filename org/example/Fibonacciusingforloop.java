package org.example;
import java.util.Scanner;
public class Fibonacciusingforloop{
    public static void main(String[] args){
        int a=10;
        int first = 0;
        int second = 1;
        int fibonacci;
        System.out.print(first + " " + second + " ");
        for(fibonacci = first + second;fibonacci<=a;fibonacci = first + second){
            fibonacci = first + second;
            first = second;
            second = fibonacci;
            System.out.print(fibonacci + " ");
        }
    }
}
