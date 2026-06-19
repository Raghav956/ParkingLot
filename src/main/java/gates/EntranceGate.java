package gates;

import java.util.UUID;

import features.Enums;
import features.ParkingLot;
import observer.events.VehicleEntryEvent;
import spots.ParkingSpot;
import tickets.Ticket;
import vehicle.IVehicle;

public class EntranceGate {
    private String gateId;
    private Boolean isOperational;
     private ParkingLot parkinglot;
   public EntranceGate(String gateId,ParkingLot parkinglot)
    {
        this.gateId=gateId;
        isOperational=true;
        this.parkinglot=parkinglot;
    }
    public String getGateID()
    {
    	return gateId;
    }
    
    public Boolean isGateOperational()
    {
        return isOperational;
    }
   public Ticket processVehicleEntry(IVehicle vehicle){
//get spot size
    	//search for available spots
	   parkinglot.notifyObservers(

		        new VehicleEntryEvent(vehicle.getVehicleNumber())

		);
    	Enums.spot_Size spotsize=vehicle.getVehicleSpotSize();
    	ParkingSpot spot=parkinglot.getRequiredSpotSize(spotsize);
    	if(spot==null)
    	{
    		System.out.println("No free spot availble");
    		return null;
    	}
    	spot.blockSpot();
    	Ticket ticket=new Ticket(UUID.randomUUID().toString(),vehicle.getVehicleNumber(),spot.getSpotID());
    	parkinglot.addToTickets(ticket);
    	spot.bookSpot(vehicle);
    	return ticket;
    	
    	
    }

}
