package org.example;
public class Practice {
    public static void main(String[] args){
        String s = "aabsgd";
        boolean found=false;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int count =0;
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                    count++;
                }
            }
            if(count==1){
                found = true;
                System.out.println(ch);
                break;
            }
        }
        if(!found){
            System.out.println("not found");
        }
    }
}
