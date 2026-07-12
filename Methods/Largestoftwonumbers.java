package Methods;

public class Largestoftwonumbers {
    public static void main(String[] args){
        Largest(40,50);
        System.out.println(Largest(40,50));
    }
    static int Largest(int a,int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }
}
