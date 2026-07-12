package Methods;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
        Factorial b = new Factorial();
        System.out.println(b.factorial(4));
    }
    int factorial(int n){
        int factorial=1;
        for(int i=1;i<=n;i++){
            factorial = factorial*i;
        }
        return factorial;
    }
}
