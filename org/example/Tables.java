package org.example;
import java.util.Scanner;
public class Tables{
    public static void main(String[] args){
        int a;
        int i;
        int table=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number: ");
        a = sc.nextInt();
        for(i=1;i<=10;i++){
            table = i * a;
            System.out.println(a + " * " + i + " = " + table);
        }
    }
}
