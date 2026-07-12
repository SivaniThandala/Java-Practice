package OOP;

public class Basic3 {
    public static void main(){
        Student s=new Student();
        s.greet();
    }
}
class Student{
    Student(){
        System.out.println("Constructor");
    }
    void greet(){
        System.out.println("Sivani");
    }
}
