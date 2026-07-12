package org.example;
import java.util.Scanner;
public class Areaofcircle {
    public static void main(String[] args){
        double a = 3.14;
        double r;
        Scanner sc = new Scanner(System.in);
        r = sc.nextDouble();
        System.out.print("The area of circle is: " + a*r*r);
        sc.close();
    }
}
