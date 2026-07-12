package OOP;

public class Basic2 {
    public static void main(String[] args) {
        Board b = new Board();
        System.out.println(b.add(5,8));
        System.out.println(Board.sum(7,8));
    }
}
class Board{
    int add(int a,int e){
        return a+e;
    }
    static int sum(int c,int d){
        return c+d;
    }
}
