package ShopModel;

public class Family {
    public static void main(String[] args) {
        FamilyBudgetDemo.Family f = new FamilyBudgetDemo.Family(10);

        f.addMember(new FamilyBudgetDemo.Member("Ганбат", 2_500_000));
        f.addMember(new FamilyBudgetDemo.Member("Оюун", 1_200_000));
        f.addMember(new FamilyBudgetDemo.Member("Болд", 500_000));
        f.addMember(new FamilyBudgetDemo.Member("Сараа", 300_000));

        System.out.printf("Нийт: %,d₮%n", f.totalIncome());
        System.out.printf("Дундаж: %,d₮%n", f.averageIncome());

        FamilyBudgetDemo.Member richest = f.getRichest();
        if (richest != null) {
            System.out.printf("Хамгийн их: %s (%,d₮)%n", richest.getName(), richest.getIncome());
        }
    }
}