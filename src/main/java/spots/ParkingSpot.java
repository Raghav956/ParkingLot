package spots;

import features.Enums;
import vehicle.IVehicle;

public class ParkingSpot {
private String spotID;
private Enums.spot_Size spotSize;
private Enums.spot_Status spotStatus;
private IVehicle parkedVehicle=null;

public ParkingSpot(String spotID,Enums.spot_Size spotSize )
{
	this.spotID=spotID;
	this.spotSize=spotSize;
	spotStatus=Enums.spot_Status.AVAILABLE;
	
	
	
}

public String getSpotID() {
	return spotID;
}

public Enums.spot_Size getSpotSize()
{
	return spotSize;
	
}
public Enums.spot_Status getspotStatus()
{
	return spotStatus;
}
public IVehicle getparkedVehicle()
{
	return parkedVehicle;
}
 public void blockSpot()
 {
	 if(spotStatus==Enums.spot_Status.AVAILABLE)
	 spotStatus=Enums.spot_Status.BLOCKED;
 }
 public void bookSpot(IVehicle vehicle)
 {
	 if(spotStatus==Enums.spot_Status.BLOCKED) {
	 spotStatus=Enums.spot_Status.BOOKED;
	 this.parkedVehicle=vehicle;}
 }
 public void releaseSpot()
 {
	 spotStatus=Enums.spot_Status.AVAILABLE;
	 this.parkedVehicle=null;
 }
 public boolean isSpotAvailable()
 {
	 if(this.spotStatus==Enums.spot_Status.AVAILABLE)
		 return true;
	 else return false;
	 
 }
 
}
