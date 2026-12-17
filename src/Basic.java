// Practicing basic Java concepts
public class Basic {

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        b1.deposit(50000);
        b1.bankBalance();
    }
}
class BankAccount{
    String bankName;
    int accountNumber;
    String city;
    int amount;
    void deposit(int amount){
        this.amount=amount;
    }
    void bankBalance(){
        System.out.println("Bank Balance "+ amount);
    }
}
