package Bird;

public class SavingsAccount extends Account {
    private double rate; // Жишээ нь 1% бол 0.01

    public SavingsAccount(String owner, double balance, double rate) {
        super(owner, balance);
        this.rate = rate;
    }

    public void addInterest() {
        double interest = balance * rate;
        deposit(interest); // deposit()-ийг дахин ашиглаж байна
    }
}
