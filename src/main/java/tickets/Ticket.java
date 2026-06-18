package tickets;

import java.util.Date;

import Features.Enums;

public class Ticket {
	private String ticketID;
	private String vehicleNumber;
	private String spotID;
	private Date entryTime;
	private Date exitTime;
	private Enums.ticket_Status ticketStatus;
	private int amount;

	public Ticket(String ticketID, String vehicleNumber, String spotID) {
		this.ticketID = ticketID;
		this.vehicleNumber = vehicleNumber;
		entryTime = new Date();
		ticketStatus = Enums.ticket_Status.PENDING;
		this.spotID = spotID;
		amount=0;

	}

	public String getTicketID() {
		return ticketID;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public String getSpotID() {
		return spotID;
	}

	public Enums.ticket_Status getTicketStatus() {
		return ticketStatus;
	}

	public Date getEntryTime() {
		return entryTime;

	}

	public Date getExitTime()

	{
		return exitTime;

	}
	public void setAmount(int amount)
	{
		this.amount=amount;
	}
	public int getAmount()
	{
		
		return amount;
	}
	public void setExitTime(Date date)
	{
		this.exitTime=date;
	}
	public int getParkingDurationInHours()
	{
		return exitTime.getHours()-entryTime.getHours();
	}
	public void updateTicketStatus(Enums.ticket_Status status)
	{
		ticketStatus=status;
	}
	
	

}
