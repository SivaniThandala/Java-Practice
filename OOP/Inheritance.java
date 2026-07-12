package OOP;

public class Inheritance {
    public static void main(String[] args){
        Child c = new Child();
        c.walk();
        c.study();
        System.out.println(c.roll);
        System.out.println(c.sum(5,9));
    }
}
class Person{
    Person(){
        System.out.println("Parent constructor");
    }
    void walk(){
        System.out.println("A person can walk");
    }
    int sum(int x,int y){
        return x+y;
    }
}
class Child extends Person{
    int roll=5;
    void study(){
        System.out.println("A student is studying");
    }
}
