package Bird;

public class AccountMain {
	    public static void main(String[] args) {
	        SavingsAccount acc = new SavingsAccount("Бат", 1000000, 0.01);

	        System.out.println("Үлдэгдэл: " + (long) acc.getBalance() + "₮");

	        acc.addInterest();
	        System.out.println("addInterest() (1%)");

	        System.out.println("Үлдэгдэл: " + (long) acc.getBalance() + "₮");
	    }
	
}
