package Bird;

public class Account {
	    protected String owner;
	    protected double balance;

	    public Account(String owner, double balance) {
	        this.owner = owner;
	        this.balance = balance;
	    }

	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	        }
	    }

	    public double getBalance() {
	        return balance;
	    }
	
}
