package Strings;

public class Findduplicates {
    public static void main(String[] args){
        String s = "banana";
        String printed="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            for(int j=i+1;j<s.length();j++){
                if((ch==s.charAt(j)) && printed.indexOf(ch)==-1){
                    printed += ch;
                    break;
                }
            }
        }
        System.out.println(printed);
    }
}
