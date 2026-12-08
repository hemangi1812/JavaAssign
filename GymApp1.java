public class GymApp1 {
    public static void main(String[] args) {
        double baseFee = 1500.0;

        Member2[] allMembers = {
            new RegularMember(101, "Riya Desai", "Vadodara", baseFee),
            new StudentMember1(102, "Aarav Shah", "Vadodara", "MSU Baroda", baseFee),
            new StudentMember1(103, "Neha Joshi", "Surat", "LDCE", baseFee),
            new premiummembers(104, "Vikram Rao", "Vadodara", 14, "Coach Dev", baseFee),
            new premiummembers(105, "Pooja Trivedi", "Ahmedabad", 19, "Coach Rohan", baseFee),
            new VipMember(106, "Ananya Mehta", "Vadodara", 2, "Coach Kabir", true, baseFee)
        };

        // Task 2: Call default-access branchName()
        System.out.println("=== Branch & Member Cards ===");
        System.out.println("Branch: " + allMembers[0].branchName());

        double membersTotal = 0.0;
        for (int i = 0; i < allMembers.length; i++) {
            Member m = allMembers[i];
            m.showCard();
            double charge = m.monthlyCharge();
            System.out.println("   Monthly Charge: ₹" + charge);
            membersTotal += charge;
        }
        System.out.println("\nMembers Monthly Charge Total: ₹" + membersTotal);

        // Task 1: Test setMonthlyFee with 450 (invalid) and 1800 (valid)
        System.out.println("\n=== Fee Validation Test ===");
        RegularMember testMember = (RegularMember) allMembers[0];
        System.out.println("Current fee for " + testMember.getName() + ": ₹" + testMember.getMonthlyFee());
        System.out.print("Setting fee to 450 -> ");
        testMember.setMonthlyFee(450);
        System.out.println("Fee after 450 test: ₹" + testMember.getMonthlyFee());

        System.out.print("Setting fee to 1800 -> ");
        testMember.setMonthlyFee(1800);
        System.out.println("Fee after 1800 test: ₹" + testMember.getMonthlyFee());

        // Restore original baseFee so totals match ₹11,900 and ₹12,500
        testMember.setMonthlyFee(baseFee);

        // Task 4: Billable[] with 6 members and 2 LockerRental objects
        System.out.println("\n=== Billable Items & Grand Total ===");
        Billable[] billables = {
            allMembers[0],
            allMembers[1],
            allMembers[2],
            allMembers[3],
            allMembers[4],
            allMembers[5],
            new LokerRental(501, "Karan Patel"),
            new LokerRental(502, "Meena Trivedi")
        };

        double grandTotal = 0.0;
        for (int i = 0; i < billables.length; i++) {
            Billable item = billables[i];
            double amount = item.monthlyCharge();
            System.out.println(item.billLabel() + " -> ₹" + amount);
            grandTotal += amount;
        }

        System.out.println("\nGrand Total Monthly Billing: ₹" + grandTotal);
    }
}