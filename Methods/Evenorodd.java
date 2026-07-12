package Methods;

import java.awt.*;

public class Evenorodd {
    public static void main(String[] args){
        System.out.println(check(1));
    }
    static String check(int a){
        if(a%2==0){
            return "even";
        }
        else{
            return "odd";
        }
    }
}
