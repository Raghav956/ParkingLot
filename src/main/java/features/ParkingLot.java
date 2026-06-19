package features;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Pricing.IPricingStrategy;
import gates.ExitGate;
import observer.Observer;
import observer.ParkingEvent;
import observer.Subject;
import observer.events.ParkingFullEvent;
import gates.EntranceGate;
import spots.ParkingSpot;
import tickets.Ticket;
import vehicle.IVehicle;

public class ParkingLot implements Subject {

	private HashMap<String, EntranceGate> entrancegate = null;
	private HashMap<String, ExitGate> exitgate = null;
	private HashMap<String, ParkingSpot> parkingspots = null;
	private HashMap<String, Ticket> tickets = null;
	private HashMap<Enums.spot_Size, List<ParkingSpot>> parkingspotsbysize ;
	private IPricingStrategy pricingStrategy;
	private List<Observer> observers;
	public ParkingLot(IPricingStrategy pricingStrategy) {
		entrancegate = new HashMap<>();
		exitgate = new HashMap<>();
		parkingspots = new HashMap<>();
		tickets = new HashMap<>();
		this.pricingStrategy=pricingStrategy;
		parkingspotsbysize = new HashMap<>();
		for (int i = 0; i < Enums.spot_Size.values().length; i++) {
			parkingspotsbysize.put(Enums.spot_Size.values()[i], new ArrayList<>());
		}
		observers=new ArrayList<>();
	}
	@Override
	public void addObserver(Observer observer) {

	    observers.add(observer);

	}

	@Override
	public void removeObserver(Observer observer) {

	    observers.remove(observer);

	}

	@Override
	public void notifyObservers(ParkingEvent event) {

	    for(Observer observer : observers)

	        observer.update(event);

	}

	public void addToEntranceGate(EntranceGate gate) {
		entrancegate.put(gate.getGateID(), gate);
	}

	public void addToExitGate(ExitGate gate) {
		exitgate.put(gate.getGateID(), gate);
	}

	public IPricingStrategy getPricingStrategy()
	{
		return this.pricingStrategy;
	}
	public void addToParkingSpots(ParkingSpot spot) {
		parkingspots.put(spot.getSpotID(), spot);
		Enums.spot_Size spotsize = spot.getSpotSize();
		parkingspotsbysize.get(spotsize).add(spot);

	}

	public void addToTickets(Ticket ticket) {
		tickets.put(ticket.getTicketID(), ticket);
	}
	
	public ParkingSpot getSpotByTicket(Ticket ticket)
	{
		String spotid=ticket.getSpotID();
		return parkingspots.get(spotid);
	}

	public ParkingSpot getRequiredSpotSize(Enums.spot_Size requiredspotsize) {
		List<ParkingSpot> exactSizeMatch = parkingspotsbysize.get(requiredspotsize);
		for (ParkingSpot spot : exactSizeMatch) {
		    if (spot.isSpotAvailable()) {
		        return spot;
		    }
		}
		// for medium just look for large
		// for small -look for medium and large

		if (requiredspotsize == Enums.spot_Size.MEDIUM) {
			List<ParkingSpot> MediumSizeMatch = parkingspotsbysize.get(Enums.spot_Size.LARGE);
			for (ParkingSpot spot : MediumSizeMatch) {
			    if (spot.isSpotAvailable()) {
			        return spot;
			    }
			}

		} else if(requiredspotsize == Enums.spot_Size.SMALL) {
			List<ParkingSpot> MediumSizeMatch = parkingspotsbysize.get(Enums.spot_Size.MEDIUM);
			List<ParkingSpot> LargeSizeMatch = parkingspotsbysize.get(Enums.spot_Size.LARGE);
			for (ParkingSpot spot : MediumSizeMatch) {
			    if (spot.isSpotAvailable()) {
			        return spot;
			    }
			}
			for (ParkingSpot spot : LargeSizeMatch) {
			    if (spot.isSpotAvailable()) {
			        return spot;
			    }
			}
			
			

		}
		notifyObservers(

		        new ParkingFullEvent()

		);
		return null;

	}

}
