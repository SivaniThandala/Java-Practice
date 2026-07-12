package OOP;

public class AccessModifiers {
    public static void main(String[] args){
        Car c= new Car();
        c.company="BMW";
        c.colour="red";
        c.speed=80;
        c.setPrice(100000);
        c.display();
    }
}
class Vehicle{
    public String company;
    String colour;
    protected int speed;
    private double price;
    public void setPrice(double price){
        this.price=price;
    }
    public double getPrice(){
        return price;
    }
}
class Car extends Vehicle{
    void display(){
        System.out.println("company: "+company+"\n"+"colour: "+colour+"\n"+"speed: "+speed);
        System.out.println("price: "+getPrice());
    }
}
