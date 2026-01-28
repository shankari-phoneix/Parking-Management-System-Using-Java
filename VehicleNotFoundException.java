package vehiclemanagement;

public class VehicleNotFoundException extends Exception 
{

    private String msg;

    public VehicleNotFoundException()
    {
    	msg=null;
    }
   
    public VehicleNotFoundException(String msg) 
    {
        super(msg);   
        this.msg = msg;
    }

   
   
    public String toString() 
    {
        return "VehicleNotFoundException: " + msg;
    }
}
