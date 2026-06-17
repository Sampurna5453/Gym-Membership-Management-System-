/**
 * Write a description of class PremiumMember here.
 * PremiumMember is a child class that includes specific methods and variables
 * that is for premium members of the gym. This class inherits super class 
 * methods and variables.
 * @author (Sampurna Bajra Bajracharya)
 * @version (Feburary 24, 2025)
 */
public class PremiumMember extends GymMember 
   {//variables
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.premiumCharge = 50000.00;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
    }

    // Getters, accessor methods
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    private int attendance = 0;
    private int loyaltyPoints = 0;
    
    public void markAttendance(){
        attendance++;
        loyaltyPoints += 10;
        System.out.println("Attendance marked for member ID " + this.getId());
        System.out.println("Current attendance:" + attendance);
        System.out.println("Loyalty points: " + loyaltyPoints);
    }
    
    // method to pay the due amount
      public String payDueAmount(double paidAmount) {
        double remainingAmount = premiumCharge - this.paidAmount;

        if (paidAmount == premiumCharge) {
            this.isFullPayment = true;
            this.paidAmount = paidAmount;
            return "Your payment has been cleared so the remaining balance is: " + remainingAmount;
        }

        if (this.isFullPayment) {
            return "Your payment has been cleared, Thank you!";
        }

        if (paidAmount > remainingAmount) {
            return "The amount paid still hasn't cleared your remaining amount so, your remaining balance is " + remainingAmount;
        }

        this.paidAmount += paidAmount;
        remainingAmount = premiumCharge - this.paidAmount;

        if (this.paidAmount == premiumCharge) {
            this.isFullPayment = true;
        }

        return "The payment has been a success! Your Remaining Amount is " + remainingAmount;
    }

    // to calculate discount
    public double calculateDiscount(double payment) {
        if (payment >= premiumCharge) {
            this.paidAmount = payment;
            this.isFullPayment = true;
            this.discountAmount = 0.1 * premiumCharge;
            System.out.println("Discounted amount provided to you is: " + this.discountAmount);
        } else {
            this.paidAmount = payment;
            this.isFullPayment = false;
            this.discountAmount = 0;
            System.out.println("No discount available. Full payment is required.");
        }
        return discountAmount;
    }
        
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
        this.attendance=0;
        this.loyaltyPoints=0;
        System.out.println("Your premium membership " +this.id +""+this.name+" has been succesfully reset.");
    }

    public void display() 
    {
        super.display(); // Call the superclass display method
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Payment Detail : " + this.isFullPayment);
        System.out.println("Remaining Balance: " + (premiumCharge - paidAmount));
        if (isFullPayment== true) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
