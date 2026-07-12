package OOP;

public class Basic1 {
    public static void main(String[] args){
        //calling non-static variables//
        Bench c = new Bench();
        c.name="Sivani";
        c.age=21;
        c.rollNo=49;
        //calling non-static method//
        c.greet();
        //calling static variables//
        Bench.college="JBREC";
        System.out.println(Bench.college);
        //calling static method//
        Bench.study();
    }
}
class Bench{
    //non- static variables//
    String name;
    int age;
    int rollNo;

    //static variables//
    static String college;

    //non-static method//
    void greet(){
        System.out.println("Name is: "+name);
        System.out.println("Age is: "+age);
        System.out.println("Roll Number is: "+rollNo);
    }
    //static method//
    static void study(){
        System.out.println("She is Studying");
    }
}
