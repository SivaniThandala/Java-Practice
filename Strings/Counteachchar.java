package Strings;

public class Counteachchar {
    public static void main(String[] args){
        String s = "banana";
        for(int i=0;i<s.length();i++){
            int count=0;
            char ch = s.charAt(i);
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                    count++;
                }
            }
            System.out.println(ch+"="+count);
        }
    }
}
