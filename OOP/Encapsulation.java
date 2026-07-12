package OOP;

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.setName("Sivani");
        b.setaccountType("Savings Account");
        b.setAge(26);
        b.setBalance(50000);
        System.out.println("Name: " + b.getHoldername());
        System.out.println("Account type: "+b.getHolderaccountType());
        System.out.println("Age: "+b.getHolderage());
        System.out.println("Balance: "+b.getBalance());
        b.deposit=5000;
        System.out.println("deposit: "+b.deposit);
    }
}
class BankAccount{
    private String holdername;
    private String holderaccountType;
    private int holderage;
    private int balance;
    int deposit; //not private//
    void setName(String holdername){
        this.holdername=holdername;
    }
    void setaccountType(String holderaccountType){
        this.holderaccountType=holderaccountType;
    }
    void setAge(int holderage){
        if(holderage>=0)
            this.holderage=holderage;
    }
    void setBalance(int balance){
        if(balance>=0){
            this.balance=balance;
        }
    }
    String getHoldername(){
        return holdername;
    }
    String getHolderaccountType(){
        return holderaccountType;
    }
    int getHolderage(){
        return holderage;
    }
    double getBalance(){
        return balance;
    }
}