package vehiclemanagement;

public class Visitorvehicle extends Vehicle 
{

    private int visitingFlatNumber;
    private double inTime;
    private double outTime;

    public Visitorvehicle() 
    {
        super();
       visitingFlatNumber = 0;
       inTime = 0;
        
    }

   
    public Visitorvehicle(String regNumber, String ownerName, long mobileNumber, int visitingFlatNumber, double inTime) 
    {
        super(regNumber, ownerName, mobileNumber);
        this.visitingFlatNumber = visitingFlatNumber;
        this.inTime = inTime;
      
    }

    public int getVisitingFlatNumber() 
    {
        return visitingFlatNumber;
    }

    public void setVisitingFlatNumber(int visitingFlatNumber) 
    {
        this.visitingFlatNumber = visitingFlatNumber;
    }

    public double getInTime() 
    {
        return inTime;
    }

    public void setInTime(double inTime) 
    {
        this.inTime = inTime;
    }

    public double getOutTime() 
    {
        return outTime;
    }

    public void setOutTime(double outTime) 
    {
        this.outTime = outTime;
    }
    public String toString() 
    {
        return super.toString() + " VisitingFlat: " + visitingFlatNumber + " InTime: " + inTime + " OutTime: " + outTime;
    }

}
