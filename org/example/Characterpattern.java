package org.example;
import java.util.Scanner;
import static java.lang.Math.E;
public class Characterpattern{
    public static void main(String[] args){
        int a=5;
        int i,j,k;
        for(i=1;i<=a;i++){
            for(k=a-1;k>=i;k--){
                System.out.print(" ");
            }
            for(j=1;j<=i;j++){
                System.out.print("A");
            }
            System.out.println();
        }
    }
}
