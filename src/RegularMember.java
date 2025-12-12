/**
 * A regular member class that extends the GymMember .
 * this class contains all the attributes and methods specific to regular members.
 * It contains methods for marking attendance, upgrading plan, and resetting member details.
 * 
 * @author: Shaurabh Koirala
 * @version: 1.0
 */

public class RegularMember extends GymMember {

    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    /**
 * 
 * @param id include the id of the member which is unique for each member.
 * @param name include the name of the member.
 * @param location include the location of the member.
 * @param phone include the phone number of the member.
 * @param email include the email of the member.
 * @param gender include the gender of the member.
 * @param DOB include the date of birth of the member.
 * @param membershipStartDate include the date when the member joined the gym.
 * @param referralSource include the name of the referral source for the member.
 */   
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB,
            String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.plan = "basic";
        this.isEligibleForUpgrade = false;
        this.price = 6_500;
        this.removalReason = "";

    }
    
    public int getAttendanceLimit() {
        return attendanceLimit;
    }

    public boolean isEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    /**
      This method is used to mark the attendance of the member and also update the
     loyalty points. If the attendance reaches the limit, the member becomes
     eligible for upgrade
    
     */
    @Override
    public void markAttendance() {
        attendance += 1;
        loyaltyPoints += 5;

        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true;
        }
    }

    /**
     * This method is used to get the price of the plan.
     * @param plan the name of the plan.
     * 
     * @return the price of the plan.
     * If the plan is not valid
     * @return -1.
     */
    
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }

    /**
     * This method is used to upgrade the plan of the member. 
     * @param upgradedPlan the name of the plan to be upgraded to.
     * 
     * @return a string message indicating the success or failure of the upgrade.
    */
    public String upgradePlan(String upgradedPlan) {
        if (isEligibleForUpgrade == false) {
            return "The Member is not eligible for upgrade.";
        }
        if (this.plan.equals(upgradedPlan)) {
            return "You are already subscribed to this plan. Please choose another plan.";
        }

        double upgradedPrice = getPlanPrice(upgradedPlan);
        if (upgradedPrice == -1) {
            return "Invalid plan name provided.Please provide a valid plan.";
        }

        this.plan = upgradedPlan;
        this.price = upgradedPrice;

        return "You have sucessfully upgraded your plan to " + upgradedPlan;
    }

    /**
     * This method is used to reset the member details. It resets the member details to the default values.
     * @param removalReason include the reason for reverting the member.
     */
    public void revertRegularMember(String removalReason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;

    }

    /**
     * This method is used to display the member details.
     * It displays the member details along with the plan and price.
     * It also displays the removal reason if it is not empty.
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
