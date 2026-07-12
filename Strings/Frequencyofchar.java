package Strings;

public class Frequencyofchar {
    public static void main(String[] args){
        String s = "Programming";
        char k = 'm';
        int count =0;
        for(int i=0; i<s.length();i++){
            if(s.charAt(i)==k){
                count++;
            }
        }
        System.out.println(count);
    }
}
