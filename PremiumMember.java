public class PremiumMember extends GymMember
{
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email,
                          String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);                      
        this.id=id;
        this.name=name;
        this.location=location;
        this.phone=phone;
        this.email=email;
        this.gender=gender;
        this.DOB=DOB;
        this.membershipStartDate=membershipStartDate;
        this.personalTrainer=personalTrainer;
        this.premiumCharge=50000.0;
        this.paidAmount=0.0;
        this.isFullPayment=false;
        this.discountAmount=0.0;
        
        
    }
    //corresponding accessor methods
    public double getPremuimCharge(){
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
    @Override
    public void markAttendance(){
        
        
           attendance++;
           loyaltyPoints+=10;
        
    }
    public String payDueAmount(double paidAmount){
       this.paidAmount=+paidAmount; //added new paid amount with the old one
    if(paidAmount==premiumCharge){
            this.isFullPayment=true;
            System.out.println("Your payment is successful");
        }
        else{
            this.isFullPayment=false; 
        }
    if(this.isFullPayment==true){
            return "You have already paid the full amount";
        }
    if(this.paidAmount+paidAmount>premiumCharge){
            return "You have paid more than premuim charge";
        }
    if(this.paidAmount<this.premiumCharge){ //Cuz if paid amt will be equal or greater there wont be any remaining amount
               double remainingAmount=this.premiumCharge-this.paidAmount;
           System.out.println(remainingAmount);
    }
    return "paidAmount";
    }
    public void calculateDiscount(){
        if(isFullPayment==true){
            discountAmount=premiumCharge-(0.10*(premiumCharge));
            System.out.println("Your discounted amount is"+discountAmount);
        }
    }
    public void revertPremiumMember(){
        super.resetMember(); //calling super class resetMember
        this.personalTrainer=" ";
        this.isFullPayment=false;
        this.paidAmount=0.0;
        this.discountAmount=0.0;
    }
    public void display(){
        super.display();
        System.out.println("Personal Trainer: " + getPersonalTrainer()+"Paid Amount: " + getPaidAmount()+"Full Payment: " + getIsFullPayment());
        double remainingAmount=this.premiumCharge-this.paidAmount;
        System.out.println("Remaining Amount:"+remainingAmount);
        if(isFullPayment==true){
            System.out.println("discount amount:" +discountAmount);
        }
    }
}
