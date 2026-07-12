package org.example;
import java.util.Scanner;
public class Reverseofnumber{
    public static void main(String[] args){
        int a;
        int reverse = 0;
        int digit;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enetr a number: ");
        a = sc.nextInt();
        while(a>0){
            digit = a%10;
            reverse = reverse*10+digit;
            a = a/10;
        }
        System.out.print("The reverse of number is: "+reverse);
    }
}
