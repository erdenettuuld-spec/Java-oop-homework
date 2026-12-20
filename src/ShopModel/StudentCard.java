package ShopModel;

public class StudentCard {
    private String name;
    private int credits;
    private double gpa;
    public static int count = 0;

    public StudentCard(String name, int credits, double gpa) {
        this.name = name;
        this.credits = Math.max(0, credits);
        this.gpa = (gpa >= 0 && gpa <= 4) ? gpa : 0.0;
        count++;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isHonor() {
        return gpa >= 3.5;
    }

    public void addCredits(int amount) {
        if (amount > 0) {
            credits += amount;
        } else {
            System.out.println("буруу утга");
        }
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4) {
            this.gpa = gpa;
        } else {
            System.out.println("буруу голч");
        }
    }
}
