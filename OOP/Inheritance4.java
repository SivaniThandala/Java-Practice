package OOP;

public class Inheritance4 {
    public static void main(String[] args){
        Manager m = new Manager("Bujji",43,50000,"IT","QA Tester");
        m.show();
        m.display();
    }
}
class Employee{
    String name;
    int age;
    int salary;
    Employee(String name,int age,int salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    void show(){
        System.out.println("Name: "+name+"\n"+"age: "+age+"\n"+"salary: "+salary);
    }
}
class Manager extends Employee{
    String department;
    String role;
    Manager(String name,int age,int salary,String department,String role){
        super(name,age,salary);
        this.department=department;
        this.role=role;
    }
    void display(){
        System.out.println("department: "+department+"\n"+"role: "+role );
    }
}