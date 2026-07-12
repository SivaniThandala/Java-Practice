package org.example;
import java.util.Scanner;
public class Pattern1{
    public static void main(String[] args){
        int i,j,a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        a = sc.nextInt();
        for(i = 1;i<=a;i++){
            for(j=1;j<=11;j++){
                System.out.println(i + " * " + j + " = " + i*j);
            }
            System.out.println();
        }
    }
}
