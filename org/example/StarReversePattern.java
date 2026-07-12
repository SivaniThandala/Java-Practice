package org.example;
import java.util.Scanner;
public class StarReversePattern{
    public static void main(String[] args){
        int i,j,a;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the input: ");
        a = sc.nextInt();
        for(i=1;i<=a;i++){
            for(j=a;j>=i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
