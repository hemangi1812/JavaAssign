

package Assignments;
public class RegularMember extends Member2 {

    RegularMember(int member2Id, String name, String city, double monthlyFee) {
        super(memberId, name, city, monthlyFee);
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }
}