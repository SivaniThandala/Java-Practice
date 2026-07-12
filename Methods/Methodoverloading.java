package Methods;

public class Methodoverloading {
    public static void main(String[] args){
        add(25,42,30);
        add(10,20);
    }
    static void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
    static void add(int x,int y){
        System.out.println(x+y);
    }
}
