package OOP;

public class Abstraction {
    public static void main(String[] args){
        Cardiology c = new Cardiology("Appollo","Hyderabad","Sivani");
        c.treatPatient();
        c.showHospital();
        c.display();
    }
}
abstract class Hospital{
    String hospitalname;
    String city;
    Hospital(String hospitalname,String city){
        this.hospitalname=hospitalname;
        this.city=city;
    }
    void showHospital(){
        System.out.println("Hospital shown");
    }
    abstract void treatPatient();
}
class Cardiology extends Hospital{
    String doctorname;
    Cardiology(String hospitalname,String city,String doctorname){
        super(hospitalname,city);
        this.doctorname=doctorname;
    }
    void display(){
        System.out.println("Hospital name: "+hospitalname+"\n"+"city: "+city+"\n"+"Docctorname"+doctorname);
    }
    void treatPatient() {
        System.out.println("Heart patients are treated");
    }
}
