public class VipMemeber extends PremiumMember {
    private boolean hasSteamAccess;

    VipMemeber(int memberId, String name, String city, int lockerNumber, String trainerName, boolean hasSteamAccess, double baseFee) {
        super(memberId, name, city, lockerNumber, trainerName, baseFee + 400.0);
        this.hasSteamAccess = hasSteamAccess;
    }

    public boolean isHasSteamAccess() {
        return hasSteamAccess;
    }

    @Override
    public double monthlyCharge() {
        return super.monthlyCharge() + 250.0;
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("   [VIP " + membershipCode() + "] Steam Access: " + (hasSteamAccess ? "Yes" : "No"));
    }

	private String membershipCode() {
		// TODO Auto-generated method stub
		return null;
	}
}