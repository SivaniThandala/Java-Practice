package org.example;
public class CharacterPattern2{
    public static void main(String[] args){
        int i,j;
        for(i=1;i<=6;i++){
            char ch='A';
            System.out.print(ch);
            for(j=2;j<=i;j++){
                ch++;
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
