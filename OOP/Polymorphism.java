package OOP;

public class Polymorphism {
    public static void main(String[] args){
        Teacher t = new Sir();
        t.eats();
        t.speaks();
        t.stays();
        Sir s = new Sir();
        s.plays();
    }
}
class Teacher{
    void speaks(){
        System.out.println("Teacher Speaks english");
    }
    void eats(){
        System.out.println("she eats Veg");
    }
    void stays(){
        System.out.println("Hyderabad");
    }
}
class Sir extends Teacher{
    void plays(){
        System.out.println("Sir plays Cricket");
    }
    @Override
    void speaks(){
        super.speaks();
        System.out.println("He Speaks tamil");
    }
    @Override
    void eats() {
        System.out.println("he eats Non-Veg");
    }
}
