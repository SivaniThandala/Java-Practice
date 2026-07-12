package org.example;
import java.util.Scanner;
public class Pattern2{
    public static void main(String[] args){
        int a;
        int i,j,k;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter: ");
        a = sc.nextInt();
        for(i=1;i<=a;i++){
            for(k=a-1;k>=i;k--){
                System.out.print(" ");
            }
            for(j=1;j <= (2 * i - 1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
