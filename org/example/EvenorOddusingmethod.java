package org.example;

public class EvenorOddusingmethod{
    public static void main(String[] args){
        evenorodd(25);
    }
    public static void evenorodd(int a){
        if(a%2==0){
            System.out.print(a+ " is "+"even");
        }
        else{
            System.out.print(a+ " is "+ "odd");
        }
    }
}
