package OOP;

public class Inheritamce2 {
    public static void main(String[] args){
        Children c = new Children();
        c.show();
        c.result();
    }
}
class Parent{
    Parent(){
        System.out.println("Parent constructor");
    }
    void show(){
        System.out.println("Hi");
    }
}
class Children extends Parent{
    Children(){
        System.out.println("Child constructor");
    }
    void result(){
        System.out.println("Child result");
    }
}