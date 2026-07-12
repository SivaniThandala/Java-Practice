package Strings;

public class Reverseeachword {
    public static void main(String[] args){
        String s = "I love java";
        String[] words = s.split(" ");
        for(int i=0;i<words.length;i++){
            String word;
            word = words[i];
            for(int j=word.length()-1;j>=0;j--){
                System.out.print(word.charAt(j));
            }
            System.out.print(" ");
        }
    }
}
