package org.example;

public class Leapyear{
    public static void main(String[] args){
        int year = 2026;
        if(year%4==0){
            if(year%100==0){
                if(year%400==0){
                    System.out.println("The year is leap year");
                }
            }
        }
        else{
            System.out.println("Not a leap year");
        }
    }
}
