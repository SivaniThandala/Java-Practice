package Strings;

public class Longestword {
    public static void main(String[] args){
        String s = "I love drawing so much";
        String[] words = s.split(" ");
        String longest = words[0];
        for(int i=0;i<words.length;i++){
            if(words[i].length()>longest.length()){
                longest=words[i];
            }
        }
        System.out.println(longest);
    }
}
