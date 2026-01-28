package vehiclemanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Parkingmanagement 
{

    ArrayList<Vehicle> allVehicles = new ArrayList<>();

    public String addVehicle(Vehicle v) throws ParkingSlotNotAvailableException 
    {

        if (allVehicles.size() == 10) 
        {
            throw new ParkingSlotNotAvailableException("No Parking Slots Available");
        }
        else
        {	

        allVehicles.add(v);
        return "Vehicle parked at slot no : " + allVehicles.size();
        }
    }

    public String setVisitorVehicleOutTime(String regNumber, int outTime) throws VehicleNotFoundException 
    {

        for (int i = 0; i < allVehicles.size(); i++) 
        {

            Vehicle v = allVehicles.get(i);

            if (v.getRegNumber().equals(regNumber)) 
            {

                Visitorvehicle vv = (Visitorvehicle) v;
                vv.setOutTime(outTime);

                return "Vehicle with Reg Number : " + regNumber + " updated successfully";
            }
        }

        throw new VehicleNotFoundException("Searched Vehicle Not Found: " + regNumber);
    }

    public int getParkedResidentVehicleCount() 
    {

        int count = 0;

        for (int i = 0; i < allVehicles.size(); i++) 
        {

            Vehicle v = allVehicles.get(i);
            ResidentVehicle rv = (ResidentVehicle) v;

            if (rv.parkingStatus == true) 
                count++;
         
        }

        return count;
    }

    public void displayAllVehicles() 
    {

        for (int i = 0; i < allVehicles.size(); i++) 
        {

            Vehicle v = allVehicles.get(i);
            System.out.println(v);
        }
    }

    public static void main(String[] args) 
    {

        Parkingmanagement pm = new Parkingmanagement();
        Scanner sc = new Scanner(System.in);

        int ch;

        do 
        {
            System.out.println("------ PARKING MANAGEMENT ------");
            System.out.println("1. Add Resident Vehicle");
            System.out.println("2. Add Visitor Vehicle");
            System.out.println("3. Set Visitor Out Time");
            System.out.println("4. Display All Vehicles");
            System.out.println("5. Parked Resident Count");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            ch = sc.nextInt();

            try 
            {
                switch (ch) 
                {

                    case 1:
                        System.out.print("Enter Reg Number: ");
                        String rreg = sc.next();

                        System.out.print("Enter Owner Name: ");
                        String rname = sc.next();

                        System.out.print("Enter Mobile Number: ");
                        long rmobile = sc.nextLong();

                        System.out.print("Enter Flat No: ");
                        int flatno = sc.nextInt();

                        System.out.print("Enter Parking Status (true/false): ");
                        boolean status = sc.nextBoolean();

                        pm.addVehicle(new ResidentVehicle(rreg, rname, rmobile, flatno, status));
                        System.out.println("Resident Vehicle Added");
                        break;

                    case 2:
                        System.out.print("Enter Reg Number: ");
                        String vreg = sc.next();

                        System.out.print("Enter Owner Name: ");
                        String vname = sc.next();

                        System.out.print("Enter Mobile Number: ");
                        long vmobile = sc.nextLong();

                        System.out.print("Enter Visiting Flat No: ");
                        int vflat = sc.nextInt();

                        System.out.print("Enter In Time: ");
                        int intime = sc.nextInt();

                        pm.addVehicle(new Visitorvehicle(vreg, vname, vmobile, vflat, intime));
                        System.out.println("Visitor Vehicle Added");
                        break;

                    case 3:
                        System.out.print("Enter Visitor Reg Number: ");
                        String search = sc.next();

                        System.out.print("Enter Out Time: ");
                        int out = sc.nextInt();

                        System.out.println(pm.setVisitorVehicleOutTime(search, out));
                        break;

                    case 4:
                        pm.displayAllVehicles();
                        break;

                    case 5:
                        System.out.println("Parked Resident Count = " + pm.getParkedResidentVehicleCount());
                        break;

                    case 6:
                       
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (Exception e) 
             {
                System.out.println(e);
             }  
            

        } while (ch != 6);
    }
}
