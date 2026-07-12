package Strings;

public class Stringsequalwithoutequals {
    public static void main(String[] args){
        String s1="Java";
        String s2="Java";
        boolean equal = true;
        if(s1.length()!=s2.length()){
            equal = false;
        }
        else{
            for(int i=0;i<s1.length();i++){
                if(s1.charAt(i)!=s2.charAt(i)){
                    equal=false;
                    break;
                }
            }
        }
        if(equal){
            System.out.println(s1 + " and "+s2+" are equal");
        }
        else{
            System.out.println(s1 + " and "+s2+" are not equal");
        }
    }
}
