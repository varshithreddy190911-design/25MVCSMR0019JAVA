package class1;
class bank{
    int amount;

    void deposite(int a){
        this.amount=this.amount+a;
    }
    void withdraw(int a){
        this.amount=this.amount-a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
}
public class bankexample {
    public static void main(String[] args) {
        bank obj=new bank();
        obj.deposite(1000);
        obj.withdraw(500);
        obj.checkbalance();
    }
}
