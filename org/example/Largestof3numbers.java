package org.example;

public class Largestof3numbers{
    public static void main(String[] args){
        int a = 15, b = 8, c = 27;
        if(a>b && a>c){
            System.out.println("a is larger than b and c");
        }
        else if(b>a && b>c){
            System.out.println("b is larger than a and c");
        }
        else{
            System.out.println("c is larger than a and b");
        }
    }
}
