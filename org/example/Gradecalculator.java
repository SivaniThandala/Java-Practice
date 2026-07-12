package org.example;
import java.util.Scanner;
public class Gradecalculator{
    public static void main(String[] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the grade: ");
        a = sc.nextInt();
        if(a>=90){
            System.out.print("Grade A");
        }
        else if(a>=75 && a<90){
            System.out.print("Grade B");
        }
        else if(a>=50 && a<75){
            System.out.print("Grade c");
        }
        else if(a>=35 && a<50){
            System.out.print("Grade D");
        }
        else{
            System.out.print("Fail");
        }
    }
}
