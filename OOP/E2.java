package OOP;

public class E2 {
    public static void main(String[] args){
        Park p = new Park("Multi-purpose Park","Hyderabad");
        System.out.println(p.getName());
        System.out.println(p.getPlace());
        p.entryticket=50;
        System.out.println(p.entryticket);
    }
}
class Park{
    private String name;
    private String place;
    int entryticket;
    Park(String name,String place){
        this.name=name;
        this.place=place;
    }
    String getName(){
        return name;
    }
    String getPlace(){
        return place;
    }
}
