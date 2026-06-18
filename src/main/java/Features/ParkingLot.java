package Features;

import java.util.HashMap;

import gates.ExitGate;
import gates.entranceGate;
import spots.ParkingSpot;
import tickets.Ticket;

public class ParkingLot {

	private HashMap<String,entranceGate> entrancegate=null;
	private HashMap<String, ExitGate> exitgate=null;
	private HashMap<String,ParkingSpot> parkingspots=null;
	private HashMap<String,Ticket> tickets=null;
	
	public ParkingLot()
	{
		 entrancegate=new HashMap<>();
		 exitgate=new HashMap<>();
		 parkingspots=new HashMap<>();
		 tickets=new HashMap<>();
	}
	
	public void addToEntranceGate(entranceGate gate)
	{
		entrancegate.put(gate.getGateID(), gate);
	}
	public void addToExitGate(ExitGate gate)
	{
		exitgate.put(gate.getGateID(), gate);
	}
	public void addToParkingSpots(ParkingSpot spot)
	{
		parkingspots.put(spot.getSpotID(),spot);
	}
	public void addToTickets(Ticket ticket)
	{
		tickets.put(ticket.getTicketID(),ticket);
	}
	
	
	
	
}
