public class StudentMember1 extends Member2 {
    private String collegeName;

    StudentMember1(int memberId, String name, String city, String collegeName, double baseFee) {
        super(memberId, name, city, baseFee * 0.80);
        this.collegeName = collegeName;
    }

    public String getCollegeName() {
        return collegeName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("   [Student " + membershipCode() + "] College: " + collegeName);
    }

    void showCollege() {
        System.out.println("Member " + getName() + " (" + membershipCode() + ") studies at " + collegeName);
    }
}