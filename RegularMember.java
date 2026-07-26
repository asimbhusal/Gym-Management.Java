import java.util.Scanner;

public class RegularMember extends GymMember
{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    private double planPrice;
    //constructor
    public RegularMember( int id, String name, String phone,String email,String gender,String DOB,String membershipStartDate,String referralSource){
        super(id,name,phone,email,gender,DOB,membershipStartDate,referralSource);
        this.isEligibleForUpgrade=false;
        this.attendanceLimit=30;
        this.plan= "basic";
        this.price=6500.0;
        this.removalReason=(" ");
        this.referralSource=referralSource;
        this.attendance=0;
    }
    //@Override
    public void markAttendance(){
        if(attendance<=attendanceLimit){
           attendance++;
           loyaltyPoints+=5;
        }
    }
    //corresponding accessor methods
    public boolean isEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }
    public void setEligibleForUpgrade(boolean isEligibleForUpgrade) {
        this.isEligibleForUpgrade = isEligibleForUpgrade;
    }
    public String getRemovalReason() {
        return removalReason;
    }
    public void setRemovalReason(String removalReason) {
        this.removalReason = removalReason;
    }
    public String getReferralSource() {
        return referralSource;
    }
    public void setReferralSource(String referralSource) {
        this.referralSource = referralSource;
    }
    public String getPlan() {
        return plan;
    }
    public void setPlan(String plan) {
        this.plan = plan;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getAttendanceLimit() {
        return attendanceLimit;
    }
    public int getAttendance() {
        return attendance;
    }
    public double getPlanPrice(String plan){
        switch(plan){
            case "basic":
                return 6500.0;
            case "standard":
                return 12500.0;
            case "deluxe":
                return 18500.0;
            default:
                return -1;//if the plan wasnot choosen or invalid plan was passed it automatically returns -1 by default
        }
    }
    public String upgradePlan(String plan){
        // If to check if the member is eligible to upgrade 
        if (getAttendance() >= attendanceLimit)
        {
            isEligibleForUpgrade = true;
        }
        else
        {
            isEligibleForUpgrade = false;
        }
        if (isEligibleForUpgrade==false){
            return "Member not eligible for upgrade";
        }
        if(this.plan==plan){
           return "Please choose the different plan"; 
        }
        if (isEligibleForUpgrade==true){
            System.out.println("You are eligible to upgrade");
            System.out.println("Which plan would like to choose");
            
            Scanner sc = new Scanner(System.in);
            String choose=sc.nextLine();
            
            switch(choose){ 
                case"basic":
                System.out.println("Your plan has been changed into basic");
                this.plan="basic";
                break;
                case"standard":
                System.out.println("Your plan has been changed into standard");
                this.plan="standard";
                break;
                case"deluxe":
                System.out.println("Your plan has been changed into deluxe");
                this.plan="deluxe";
                break;
                default: 
                    System.out.println("Invalid Plan");
            }
        }
        else{
            return "you arenot eligible to upgrade";
        }
        return plan;
    }
    public void revertRegularMember(String removalReason){
        resetMember();
        this.isEligibleForUpgrade=false;
        this.plan="basic";
        this.price=6500.0;
        this.removalReason=removalReason;
    }
    //It overrides the display method of parent class GymMember
    @Override
    public void display(){
        super.display();
        System.out.println("Plan: " + getPlan()+"Price: " + getPrice());
        if (!removalReason.equals(""))
        {
            System.out.println("Removal Reason: " + getRemovalReason());
        }
    }
}

