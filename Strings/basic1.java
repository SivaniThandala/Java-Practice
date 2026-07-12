package Strings;
import java.util.Scanner;
public class basic1{
    public static void main(String[] args){
        String s;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name: ");
        s = sc.nextLine();
        System.out.println("The length of the name is: "+ s.length());
        System.out.println("The element of the name is: "+ s.charAt(3));
        System.out.println("The String of the name may contain: "+ s.contains("va"));
        System.out.println("The uppercase of the name is: "+ s.toUpperCase());
        System.out.println("The lowercase of the name is: "+ s.toLowerCase());
        System.out.println("The name starts with: "+ s.startsWith("M"));
        System.out.println("The name ends with: "+ s.endsWith("i"));
        System.out.println("The first index of letter S is: "+ s.indexOf('S'));
        System.out.println("The last index of letter S is: "+ s.lastIndexOf('S'));
        System.out.println("The char is: "+ s.charAt(0));
        System.out.println("the substring of name is: "+s.substring(1,5));
    }
}
