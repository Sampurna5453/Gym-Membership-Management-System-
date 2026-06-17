/**
 * Write a description of class GymMember here.
 * The GymMember class is an abstract class which provides structure and 
 * helps functioning mangaging gym member. This class is a parent class
 * which forms the foundation for other classes.
 * @author (Sampurna Bajra Bajracharya)
 * @version (Feburary 24, 2025)
 */


public abstract class GymMember
{//variables
    protected  int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;

    // In GymMember.java
    

    //constructor 
    public GymMember(int id1, String name1, String location1, String phone1, String email1, String gender1, String DOB1, String membershipStartDate1){
        this.attendance=0;
        this.id=id1;
        this.name=name1;
        this.location=location1;
        this.phone=phone1;
        this.email=email1;
        this.gender=gender1;
        this.DOB=DOB1;
        this.membershipStartDate=membershipStartDate1;
        this.loyaltyPoints = 0.0;
        this.activeStatus = false;
    }
    
    //getters method
    public int getId(){
        return id;
    }
    
    public String getname() {
        return name;
    }

    public String getlocation() {
        return location;
    }

    public String getphone() {
        return phone;
    }

    public String getemail() {
        return email;
    }

    public String getgender() {
        return gender;
    }

    public String getDOB() {
        return DOB;
    }

    public String getmembershipStartDate() {
        return membershipStartDate;
    }

    public int getattendance() {
        return attendance;
    }

    public double getloyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean activeStatus() {
        return activeStatus;
    }

    
    //setters method 
    public void setactiveStatus(boolean activeStatus1) {
    this.activeStatus = activeStatus1;
}
public void setId(int id) {
    this.id = id;
}

public void setName(String name) {
    this.name = name;
}

public void setLocation(String location) {
    this.location = location;
}

public void setPhone(String phone) {
    this.phone = phone;
}

public void setEmail(String email) {
    this.email = email;
}

public void setGender(String gender) {
    this.gender = gender;
}

public void setDOB(String DOB) {
    this.DOB = DOB;
}

public void setMembershipStartDate(String membershipStartDate) {
    this.membershipStartDate = membershipStartDate;
}

public void setAttendance(int attendance) {
    this.attendance = attendance;
}

public void setLoyaltyPoints(double loyaltyPoints) {
    this.loyaltyPoints = loyaltyPoints;
}

public void setActiveStatus(boolean activeStatus) {
    this.activeStatus = activeStatus;
}


//abstract method of markAttedance()
public abstract void markAttendance();
   
   //new method activatemembership and deacticatememehsip
   public void activateMembership()
   {
       //to avoid clicking 3 4 times
       if (!this.activeStatus) 
       {
       this.activeStatus=true;
       System.out.println("Your membership" +this.id +"has been activated");
    }
   else{
   System.out.println("Your membership " +this.id +" has already been  activated");
}
}


    public void deactivateMembership()
    {//off membership
if (this.activeStatus) 
{
    this.activeStatus= false;
       System.out.println("Your membership " +this.id +" has been deactivated");
   }
   else
   {
       
   System.out.println("Your membership " +this.id +" has already been deactivated");
}
}

//new method resetMember() to reset the form
   public void resetMember(){
       this.activeStatus=false;
       this.attendance=0;
       this.loyaltyPoints=0.0;
       System.out.println("Your membership " +this.id +""+this.name+" has been succesfully reset.");
   }//to reset the member 
   
   //display all the variables
   public void display(){
       if(activeStatus=true)
       {
       System.out.println("Your id is= "+id);
       System.out.println("Your name is= "+name);
       System.out.println("Your location is= "+location);
       System.out.println("Your phone is= "+phone);
       System.out.println("Your email is= "+email);
       System.out.println("Your DOB is= "+DOB);
       System.out.println("Your membership Start Date is= "+membershipStartDate);
       System.out.println("Your attedance is= "+attendance);
       System.out.println("Your loyaltyPoints is= "+loyaltyPoints);
       System.out.println("Your Active Status is= " + (activeStatus ? "Active" : "Inactive"));
    }
    else{
      System.out.println("Your membership" +this.id +"is deactivated");

    }
   }
}
