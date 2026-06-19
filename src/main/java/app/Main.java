package app;


import Pricing.HourlyPricingStrategy;
import Pricing.IPricingStrategy;
import features.Enums;
import features.ParkingLot;
import gates.EntranceGate;
import gates.ExitGate;
import observer.Admin;
import payments.IPaymentMethod;
import payments.UPI;
import spots.ParkingSpot;
import tickets.Ticket;
import vehicle.IVehicle;
import vehicle.VehicleFactory;

public class Main {
    public static void main(String[] args)
    {
    	IPricingStrategy pricingStrategy = new HourlyPricingStrategy();

    	ParkingLot parkingLot = new ParkingLot(pricingStrategy);
    	
    	Admin admin = new Admin("Raghav");

    	parkingLot.addObserver(admin);
    	EntranceGate entrance1 = new EntranceGate("ENT1", parkingLot);
    	EntranceGate entrance2 = new EntranceGate("ENT2", parkingLot);

    	ExitGate exit1 = new ExitGate("EXIT1", parkingLot);
    	ExitGate exit2 = new ExitGate("EXIT2", parkingLot);
    	
    	parkingLot.addToEntranceGate(entrance1);
    	parkingLot.addToEntranceGate(entrance2);

    	parkingLot.addToExitGate(exit1);
    	parkingLot.addToExitGate(exit2);
    	
    	parkingLot.addToParkingSpots(
    	        new ParkingSpot("S1", Enums.spot_Size.SMALL));

    	parkingLot.addToParkingSpots(
    	        new ParkingSpot("S2", Enums.spot_Size.SMALL));

    	parkingLot.addToParkingSpots(
    	        new ParkingSpot("M1", Enums.spot_Size.MEDIUM));

    	parkingLot.addToParkingSpots(
    	        new ParkingSpot("L1", Enums.spot_Size.LARGE));
    	
    	IVehicle car = VehicleFactory.createVehicle(
    	        Enums.vehicle_Type.CAR,
    	        "UP32AB1234");

    	IVehicle bike = VehicleFactory.createVehicle(
    	        Enums.vehicle_Type.BIKE,
    	        "UP32CD5678");
    	
    	
    	Ticket ticket1 = entrance1.processVehicleEntry(car);
    	//System.out.println("Ticket is="+ ticket1);
    	try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	IPaymentMethod payment = new UPI();
    	exit1.processVehicleExit(ticket1, payment);
    	
    	System.out.println(ticket1.getAmount());

    	System.out.println(ticket1.getTicketStatus());

    	System.out.println("Ticket is="+ ticket1);
    	
    	
    }
}
