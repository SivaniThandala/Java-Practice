package Strings;
import java.util.Scanner;
public class Firstnonrepeatingchar {
    public static void main(String[] args) {
        String s;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string: ");
        s = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch == s.charAt(j)) {
                    count++;
                }
            }
            if (count == 1) {
                found = true;
                System.out.println("the first non repeating char is: " + ch);
                break;
            }
        }
            if (!found) {
                System.out.println("element not found");
            }
        }
    }
