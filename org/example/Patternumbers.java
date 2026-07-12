package org.example;
import java.util.Scanner;
public class Patternumbers{
    public static void main(String[] args){
        int a;
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter: ");
        a = sc.nextInt();
        for(i=1;i<=a;i++){
            for(j=1;j<=i;j++){
                System.out.print(j+ " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
