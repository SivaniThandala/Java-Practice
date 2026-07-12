package OOP;

public class Basic {
    public static void main(String[] args){
        Pencil p1 = new Pencil("Chinni",25);
        Pencil p2 = new Pencil("Ramu",22);
        p1.display();
        p2.display();
    }
}
class Pencil{
    String name;
    int age;
    Pencil(String name,int age){
        this.name =name;
        this.age = age;
    }
    void display(){
        System.out.print(name+" ");
        System.out.print(age+" ");
        System.out.println();
    }
}
