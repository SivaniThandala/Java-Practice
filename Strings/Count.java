package Strings;

public class Count {
    public static void main(String[] args){
        String c = "Bhavani@123";
        int vowels=0;
        int consonants=0;
        int num=0;
        int specialchar=0;
        for(int i=0; i<c.length();i++){
            char ch = c.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vowels++;
            }
            else if(Character.isDigit(ch)){
                num++;
            }
            else if(ch>='A' && ch<='Z'||ch>='a' && ch<='z'){
                consonants++;
            }
            else{
                specialchar++;
            }
        }
        System.out.println(vowels);
        System.out.println(num);
        System.out.println(specialchar);
        System.out.println(consonants);
    }
}
