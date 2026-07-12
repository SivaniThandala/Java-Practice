package Strings;

public class Exceptionhandling {
    public static void main(String[] args){
        int a=10;
        int b=0;
        try{
            int c = a/b;
        }
        catch(Exception e){
            System.out.println("Cannot divide by zero");
        }
        finally{
            System.out.println("The block always executes");
        }
        System.out.println("Program ended.");
    }
}
