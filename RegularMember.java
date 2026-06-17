
/**
 * Write a description of class RegularMember here.
 * RegularMember is a child class that includes specific methods and variables
 * that is for regular members of the gym. This class inherits super class 
 * methods and variables as well.
 * @author (Sampurna Bajra Bajracharya )
 * @version (Feburary 24, 2025)
 */
public class RegularMember extends GymMember 
{//varirables
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
//constructor
   public RegularMember(int id, String name, String location, String phone, String email,
   String gender, String DOB, String membershipStartDate, String referralSource) 
   {
        // Calling superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.attendanceLimit= 30; //Maximum attendance 
        this.isEligibleForUpgrade = false; //default  
        this.plan = "basic";  //default plan             
        this.price = 6500;   //default price              
        this.removalReason = ""; //default reason
   }
   
    // Accessor methods,getter method 
    public int getAttendanceLimit() {
        return attendanceLimit;
    }
    
     public boolean getisEligibleForUpgrade() {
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
    
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade = true;
        }
        System.out.println("Attendance marked for member ID " + this.getId());
        System.out.println("Current attendance:" + attendance);
        System.out.println("Loyalty points: " + loyaltyPoints);
        if (isEligibleForUpgrade) {
            System.out.println("Member is now eligible for an upgrade.");
        }
    }

    
    //method to get price of a plan
    public double getPlanPrice(String plan)
    {
         switch (plan) 
         {
            case "basic":
                this.price=6500;
                this.plan="basic";
                System.out.println("You have subscribed to our Basic Plan");
                return this.price;
                
            case "standard":
                this.price=12500;
                System.out.println("You have subscribed to our Standard Plan");
                return this.price;
                
            case "deluxe":
                this.price=18500;
                System.out.println("You have subscribed to our Deluxe Plan");
                return this.price;
            default://invalid plan
                System.out.println("Please enter an appropriate plan");
                return -1;
    }
}

    //method to upgrade the plan
 public String upgradePlan(String Plan2) {
    if (Plan2.equals(plan)) {
        return "You have already subscribed to the " + Plan2 + " plan.";
    }

    if (!isEligibleForUpgrade) {
        return "Sorry, you are not eligible to upgrade the plan.";
    }

    // Getting the price of the new plan
    double Price2 = getPlanPrice(Plan2);
    // Checking if the plan is valid
    if (Price2 == -1) {
        return "Invalid plan selected.";
    }

    // Upgrading the plan
    this.plan = Plan2;
    this.price = Price2;
    return "Congratulations! Your plan has been upgraded to " + plan + " with a price of " + price + ".";
}

    // Method to reset the regularMember
 public void revertRegularMember(String removalReason)
 {
        super.resetMember();  //calling resetmember method of superclass
        this.isEligibleForUpgrade = false; 
        this.plan = "basic";  
        this.price = 6500;    
        this.removalReason = removalReason;  //writing removal reason
        System.out.println("Your regular membership " +this.id +""+this.name+" has been succesfully reset.");

    }

    // Method to display details of regularMember
    public void display() 
    {
        super.display();  //calling display method of superclass
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if(this.removalReason!= "")
        {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}


