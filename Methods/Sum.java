package Methods;
import java.util.Scanner;
public class Sum {
    public static void main(String[] args){
        int x;
        int y;
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();
        y = sc.nextInt();
        int result = sum(x,y);
        System.out.println(result);
    }
    static int sum(int a, int b){
        return a+b;
    }
}
