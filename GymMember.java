public abstract class GymMember
{
    protected int id;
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
    //constructor
    GymMember(int id, String name, String location, String phone,String email,String gender,String DOB,String membershipStartDate){
    this.id=id;
    this.name=name;
    this.location=location;
    this.phone=phone;
    this.email=email;
    this.gender=gender;
    this.DOB=DOB;
    this.membershipStartDate=membershipStartDate;
    this.attendance=0;
    this.loyaltyPoints=0.0;
    this.activeStatus= false;    
    }
    //corresponding accessor methods
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getLocation(){
        return location;
    }
    public String getPhone(){
        return phone;
    }
    public String getEmail(){
        return email;
    }
    public String getGender(){
        return gender;
    }
    public String getDOB(){
        return DOB;
    }
    public int getAttendance()
    {
        return attendance;
    }
    public String getMembershipStartDate(){
        return membershipStartDate;
    }    
    public double getLoyaltyPoints(){
        return loyaltyPoints;
    }
    public boolean getActiveStatus(){
        return activeStatus;
    }
    abstract void markAttendance();
    public void  activeMembership()
    {
        this.activeStatus = true; //active status is setted to true
        
    }
    public void  deactiveMembership(){
        if(this.activeStatus==true){ //active status must be true in order to deactivate
            this.activeStatus=false;
    }
    }
    public void resetMember(){
       this.activeStatus=false;
       this.attendance= 0;
       this.loyaltyPoints= 0.0;
    }
    public void display(){
        System.out.println("ID"+getId()+",Name"+getName()+",Location"+getLocation()+",Phone"+getPhone()+",email"+getEmail()+",gender"+getGender()+",DOB"+getDOB()+",membershipStartDate"+getMembershipStartDate()+",Attendance"+getAttendance()+",LoyaltyPoints"+getLoyaltyPoints()+",ActiverStatus"+getActiveStatus());
    }
}
