package Strings;

public class Countcases {
    public static void main(String[] args){
        String s = "SubhAsHinI123";
        int uppercase=0;
        int lowercase=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isUpperCase(ch)){
                uppercase++;
            }
            else if(Character.isLowerCase(ch)){
                lowercase++;
            }
        }
        System.out.println(uppercase);
        System.out.println(lowercase);
    }
}
