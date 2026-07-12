package Strings;

import java.sql.SQLSyntaxErrorException;

public class Basic2{
    public static void main(String[] args){
        String s1 = "chinni";
        String s2 = "chinni";
        String s3 = "Chinni";
        System.out.println(s1.length());
        System.out.println(s1.equals(s3));
        System.out.println(s2.equalsIgnoreCase(s3));
    }
}
