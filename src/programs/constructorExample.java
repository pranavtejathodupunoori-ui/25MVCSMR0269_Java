package programs;

class Bank {
    int amount;

    void deposite(int amount) {
        this.amount = amount;
    }

    void bankBalance() {
        System.out.println(amount);
    }


}


public class constructorExample {

    public static void main(String[] args) {
        Bank obj = new Bank();

        obj.deposite(1000);
        obj.bankBalance();
    }
}
