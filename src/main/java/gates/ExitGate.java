package gates;

import java.util.Date;

import Pricing.IPricingStrategy;
import features.Enums;
import features.ParkingLot;
import observer.events.PaymentEvent;
import observer.events.SpotAvailableEvent;
import observer.events.VehicleExitEvent;
import payments.IPaymentMethod;
import spots.ParkingSpot;
import tickets.Ticket;
import vehicle.IVehicle;

public class ExitGate {
    private String gateId;
    private Boolean isOperational;
    private ParkingLot parkinglot;
   
   
    public ExitGate(String gateId, ParkingLot parkingLot)
    {
        this.gateId=gateId;
        isOperational=true;
       this.parkinglot=parkingLot;
       
        
        
        
    }
    public String getGateID()
    {
    	return gateId;
    }
    public Boolean isGateOperational()
    {
        return isOperational;
    }
    public void processVehicleExit(Ticket ticket,IPaymentMethod paymentMethod){
    	if(ticket.getTicketStatus()==Enums.ticket_Status.EXPIRED)
    	{
    		System.out.println("Ticket has Expired");
    		throw new RuntimeException("Ticket has expired");
    	}
    	ticket.setExitTime(new Date());
    	ParkingSpot spot=parkinglot.getSpotByTicket(ticket);
    	 if (spot == null) {
    	        throw new RuntimeException("Parking spot not found.");
    	    }
    	IVehicle parkedvehicle=spot.getparkedVehicle();
    	 if (parkedvehicle == null) {
    	        throw new RuntimeException("No vehicle parked in the spot.");
    	    }
    	
    
    	int amount=parkinglot.getPricingStrategy().calculatePrice(ticket,parkedvehicle);
    	ticket.setAmount(amount);
    	
    	Enums.payment_Status status = paymentMethod.makePayment(amount);

        if (status == Enums.payment_Status.SUCCESS) {
        	parkinglot.notifyObservers(

        	        new PaymentEvent(true, amount)

        	);
            ticket.updateTicketStatus(Enums.ticket_Status.PAID);
            spot.releaseSpot();
            parkinglot.notifyObservers(

                    new SpotAvailableEvent(spot.getSpotID())

            );
        } else {
        	throw new RuntimeException("Payment Failed");
        }
        parkinglot.notifyObservers(

                new VehicleExitEvent(ticket.getVehicleNumber())

        );
    	
   
    }

}
