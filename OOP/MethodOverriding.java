package OOP;

public class MethodOverriding {
    public static void main(String[] args){
        Sky s = new Sky();
        s.colours();
        System.out.println(s.colour="red");
    }
}
class Rainbow{
    String colour;
    void colours(){
        System.out.println("Rainbow colours");
    }
}
class Sky extends Rainbow{
    @Override
    void colours(){
        super.colours();
        System.out.println("we can see Rainbow in the sky");
    }
}