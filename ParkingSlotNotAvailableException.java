package vehiclemanagement;

public class ParkingSlotNotAvailableException extends Exception 
{

    private String msg;
    
    public ParkingSlotNotAvailableException()
    {
    	msg=null;
    }
    
    public ParkingSlotNotAvailableException(String msg) 
    {
        super(msg);
        this.msg = msg;
    }

  
    public String toString() 
    {
        return "ParkingSlotNotAvailableException: " + msg;
    }
}
