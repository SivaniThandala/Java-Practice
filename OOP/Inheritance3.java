package OOP;

public class Inheritance3 {
    public static void main(String[] args){
        Class a = new Class("Chinni",25,8);
        a.see();
        a.display();
    }
}
class Chair{
    String name;
    int age;
    Chair(String name,int age){
        this.name = name;
        this.age = age;
    }
    void see(){
        System.out.println(name);
        System.out.println(age);
    }
}
class Class extends Chair{
    int sum;
    Class(String name,int age,int sum){
        super(name,age);
        this.sum=sum;
    }
    void display(){
        System.out.println(sum);
    }
}

