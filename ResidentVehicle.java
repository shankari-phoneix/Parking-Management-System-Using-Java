package vehiclemanagement;

public class ResidentVehicle extends Vehicle 
{
	
	int flatNumber;
	boolean parkingStatus;

	    public ResidentVehicle() 
	    {
			super();
			flatNumber=0;
			parkingStatus=false;
			
	    }
	
	    public ResidentVehicle(String regNumber, String ownerName, long mobileNumber, int flatNumber, boolean parkingStatus) 
	    {
	        super(regNumber, ownerName, mobileNumber);
	        this.flatNumber = flatNumber;
	        this.parkingStatus = parkingStatus;
	    }

	    public int getFlatNumber() 
	    {
	        return flatNumber;
	    }

	    public void setFlatNumber(int flatNumber) 
	    {
	        this.flatNumber = flatNumber;
	    }

	    public boolean isParkingStatus() 
	    {
	        return parkingStatus;
	    }

	    public void setParkingStatus(boolean parkingStatus) 
	    {
	        this.parkingStatus = parkingStatus;
	    }
	    public String toString() 
	    {
	        return super.toString() + " FlatNo: " + flatNumber + " Parked: " + parkingStatus;
	    }

	}
