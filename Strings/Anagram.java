package Strings;
import java.util.Arrays;
public class Anagram {
    public static void main(String[] args){
        String a = "silent";
        String b = "Buntyy";
        char[] s = a.toCharArray();
        char[] t = b.toCharArray();
        Arrays.sort(s);
        Arrays.sort(t);
        boolean anagram = true;
            for(int i=0;i<s.length;i++){
                if(s[i]!=t[i]){
                    anagram = false;
                    break;
                }
            }
            if(anagram){
                System.out.println("anagram");
            }
            else{
                System.out.println("Not anagram");
            }
    }
}
