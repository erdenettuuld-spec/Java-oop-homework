package ShopModel;

public class StudentMain {
	public static void main(String[] args) {
        StudentCard bold = new StudentCard("Болд", 30, 3.6);
        StudentCard saraa = new StudentCard("Сараа", 15, 3.2);

        System.out.println(bold.getName() + ": " + bold.getCredits() + " кредит, голч "
                + bold.getGpa() + ", онц: " + bold.isHonor());

        System.out.print("addCredits(-5): ");
        bold.addCredits(-5);

        System.out.print("setGpa(4.5): ");
        bold.setGpa(4.5);

        System.out.println("Нийт карт: " + StudentCard.count);
    }
}
	
