package OOP;

public class Interface {
    public static void main(String[] args){
        SmartPhone s = new SmartPhone();
        s.play();
        s.record();
    }
}
interface Playable{
    void play();
}
interface Recordable{
    void record();
}
class SmartPhone implements Playable, Recordable{
    @Override
    public void play(){
        System.out.println("She can play cricket");
    }
    public void record(){
        System.out.println("She records every happy moments she faces in her life");
    }
}
