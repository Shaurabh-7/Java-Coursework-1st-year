/** A class for PremiumMember which extends GymMember class.
 * It contains attributes and methods specific to premium members.
 * 
 * @author: Shaurabh Koirala
 * @version: 1.0
 */
public class PremiumMember extends GymMember {


    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    private final double  DISCOUNT_PERCENTAGE = 0.1;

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
 * @param personalTrainer include the name of the personal trainer assigned to the member.
 */   

     public PremiumMember(int id, String name, String location, String phone,
            String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);

        this.personalTrainer = personalTrainer;
        this.premiumCharge = 50_000;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
    }

    
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean isFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    
    @Override
    public void markAttendance() {
        attendance += 1;
        loyaltyPoints += 10;
    }


    /**
     * * This method is used to pay the due amount for the premium member.
     * @param paidAmount the amount paid by the member.
     * It checks if the payment is already completed or if the paid amount exceeds the
     * premium charge.
     * If the payment is successful  
     * 
     * @return the remaining amount to be paid.
     */

    public String payDueAmount(double paidAmount) {
        
        if (isFullPayment) {
            return "The payment is already completed.";
        }else if((this.paidAmount + paidAmount ) > premiumCharge){
            return "The total amount exceeds the required premium charge.";
        }else{
            this.paidAmount += paidAmount;
            double remainingAmount = premiumCharge - this.paidAmount;
            isFullPayment = (this.paidAmount == premiumCharge); 
            return " The remaining amount is: " + remainingAmount + " Rupees.";
        }
        
    }


    /**
     *  This method is used to calculate the discount for the premium member.
     * It checks if the payment is full and applies a 10% discount on the premium charge.
     * If the payment is not full, it informs the user that full payment is required.           
     */
    public double calculateDiscount() {
        if (isFullPayment) {
            discountAmount = DISCOUNT_PERCENTAGE * premiumCharge;
            System.out.println("Discount applied: " + discountAmount);
            return discountAmount;
        } else {
            System.out.println("No discount applied. Full payment required.");
            return 0;
        }
    }

    /**
     * This method is used to reset the premium member's details.
     * It resets the personal trainer, payment status, paid amount, and discount amount.
     * It also calls the resetMember method from the GymMember class to reset the member's details.
     */

    
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = null;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    /**
     * This method is used to display the details of the premium member.
     * It calls the display method from the GymMember class to display the common details.
     * It then displays the premium member-specific details such as personal trainer,
     * paid amount, full payment status, remaining amount, and discount amount if applicable.
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer is: " + personalTrainer);
        System.out.println("Paid Amount is: " + paidAmount);
        System.out.println("Full Payment Status: " + (isFullPayment ? "Yes" : "No"));
        double remainingAmount = premiumCharge - this.paidAmount;
        System.out.println("Remaining Amount to Pay: " + remainingAmount);
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }

}
