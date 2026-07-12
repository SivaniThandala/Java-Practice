package OOP;

public class Basic4 {
    public static void main(String[] args){
        Students s1 = new Students("Bhanu",21,24);
        Students s2 = new Students("Chinni",25,49);
        s1.result();
        s2.result();
        Students.a=5;
        Students.d=3;
        Students.sum();
    }
}
class Students{
    String name;
    int age;
    int rollno;
    //constructor creation or calling//
    Students(String s,int a,int r){
        name =s;
        age =a;
        rollno =r;
    }
    void result(){
        System.out.print(name+" ");
        System.out.print(age+" ");
        System.out.print(rollno+" ");
        System.out.println("");
    }
    //static variable//
    static int a;
    static int d;
    static void sum(){
        System.out.println(a+d);
    }
}
