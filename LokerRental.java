public class LokerRental implements Billable {
    private int rentalId;
    private String renterName;

    LokerRental(int rentalId, String renterName) {
        this.rentalId = rentalId;
        this.renterName = renterName;
    }

    @Override
    public double monthlyCharge() {
        return 300.0;
    }

    @Override
    public String billLabel() {
        return "Locker Rental #" + rentalId + " (" + renterName + ")";
    }
}