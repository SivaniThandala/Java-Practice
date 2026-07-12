package org.example;

public class Prime {
    public static void main(String[] args) {
        int n = 4;
        boolean prime =true;
        if(n<=1){
            prime = false;
        }
        else{
            for(int i=2;i<n;i++){
                if(n%i==0){
                    prime=false;
                    break;
                }
            }
        }
        if(prime){
            System.out.print("Prime");
        }
        else{
            System.out.print("not prime");
        }
    }
}
