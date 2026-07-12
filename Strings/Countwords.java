package Strings;

public class Countwords {
    public static void main(String[] args){
        String s = "my name";
        int words=1;
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)==' ') {
                words++;
            }
        }
        System.out.println(words);
    }
}
