public class premiummembers extends Member2 {
    private int lockerNumber;
    private String trainerName;

    premiummembers(int memberId, String name, String city, int lockerNumber, String trainerName, double baseFee) {
        super(memberId, name, city, baseFee + 800.0);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }

    public int getLockerNumber() {
        return lockerNumber;
    }

    public String getTrainerName() {
        return trainerName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee() + 150.0;
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("   [Premium " + membershipCode() + "] Locker: #" + lockerNumber + " | Trainer: " + trainerName);
    }
}