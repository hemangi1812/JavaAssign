package Assignments;
public abstract class Member2 implements Billable {
    private int memberId;
    private String name;
    private String city;
    private double monthlyFee;

    Member2(int memberId, String name, String city, double monthlyFee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    public Member2(Object memberId2, String name2, String city2, double monthlyFee2) {
		// TODO Auto-generated constructor stub
	}

	// Public getters for all fields
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    // Public setters only for name, city, and monthlyFee
    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee < 500.0 || monthlyFee > 5000.0) {
            System.out.println("Invalid fee");
            return;
        }
        this.monthlyFee = monthlyFee;
    }

    // Protected method used by subclasses
    protected String membershipCode() {
        return "GYM-" + memberId;
    }

    // Default (package-private) method
    String branchName() {
        return "Karelibagh Branch";
    }

    @Override
    public abstract double monthlyCharge();

    @Override
    public String billLabel() {
        return membershipCode() + " - " + name + " (" + branchName() + ")";
    }

    double renewalAmount(int months) {
        return months * monthlyCharge();
    }

    double renewalAmount(int months, String couponCode) {
        double amount = renewalAmount(months);
        if ("GYM10".equals(couponCode)) {
            return amount * 0.90;
        }
        return amount;
    }

    void showCard() {
        System.out.println("Code: " + membershipCode() + " | Name: " + name +
                           " | City: " + city + " | Base Fee: ₹" + monthlyFee);
    }
}