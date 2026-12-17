package week1.programs;
class Bank{

    int amount;

    void deposit(int a){
        this.amount=a;
    }
    void withdraw(int b){
        if (this.amount>b){
            this.amount=this.amount-b;
        }else{
            System.out.println("insufficient ");
        }

    }
    void checkBalance(){
        System.out.println(amount);
    }

}
public class bankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit(25000);
        obj.checkBalance();
        obj.withdraw(50000);
    }
}
