package tickets;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import features.Enums;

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
	 private long getParkingDurationInMillis() {
	        if (entryTime == null || exitTime == null) {
	            throw new IllegalStateException("Entry time or exit time is not set.");
	        }

	        return exitTime.getTime() - entryTime.getTime();
	    }

	    public long getParkingDurationInMinutes() {
	        return TimeUnit.MILLISECONDS.toMinutes(getParkingDurationInMillis());
	    }

	    public long getRoundedParkingDurationInHours() {

	        long minutes = getParkingDurationInMinutes();

	        if (minutes == 0 && getParkingDurationInMillis() > 0) {
	            return 1;
	        }

	        return (minutes + 59) / 60;
	    }
	
	    @Override
	    public String toString() {
	        return "Ticket{" +
	                "ticketID='" + ticketID + '\'' +
	                ", vehicleNumber='" + vehicleNumber + '\'' +
	                ", spotID='" + spotID + '\'' +
	                ", entryTime=" + entryTime +
	                ", exitTime=" + exitTime +
	                ", ticketStatus=" + ticketStatus +
	                ", amount=" + amount +
	                '}';
	    }
	

}
