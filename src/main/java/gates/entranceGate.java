package gates;

public class entranceGate {
    private String gateId;
    private Boolean isOperational;
    entranceGate(String gateId)
    {
        this.gateId=gateId;
        isOperational=true;
    }
    public String getGateID()
    {
    	return gateId;
    }
    
    public Boolean isGateOperational()
    {
        return isOperational;
    }
    void processVehicleEntry(){
//get spot size
    	//search for available spots
    }

}
