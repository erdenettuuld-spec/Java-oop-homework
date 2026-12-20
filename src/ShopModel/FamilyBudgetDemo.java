package ShopModel;

public class FamilyBudgetDemo {

    static class Member {
        private String name;
        private long income;

        public Member(String name, long income) {
            this.name = name;
            this.income = 0;
            setIncome(income);
        }

        public String getName() {
            return name;
        }

        public long getIncome() {
            return income;
        }

        public void setIncome(long income) {
            if (income < 0) {
                System.out.println("Буруу орлого: сөрөг байж болохгүй (" + name + ")");
                return;
            }
            this.income = income;
        }
    }

    static class Family {
        private Member[] members;
        private int count;

        public Family(int capacity) {
            members = new Member[capacity];
            count = 0;
        }

        public void addMember(Member m) {
            if (count >= members.length) {
                System.out.println("Гэр бүлийн бүртгэл дүүрсэн байна");
                return;
            }
            members[count] = m;
            count++;
        }

        public long totalIncome() {
            long sum = 0;
            for (int i = 0; i < count; i++) {
                sum += members[i].getIncome();
            }
            return sum;
        }

        public long averageIncome() {
            if (count == 0) {
                return 0;
            }
            return totalIncome() / count;
        }

        public Member getRichest() {
            if (count == 0) {
                return null;
            }
            Member richest = members[0]; // аварга загварын эхлэл
            for (int i = 1; i < count; i++) {
                if (members[i].getIncome() > richest.getIncome()) {
                    richest = members[i];
                }
            }
            return richest;
        }
    }
}