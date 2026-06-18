package gates;

import vehicle.IVehicle;

public class ExitGate {
    private String gateId;
    private Boolean isOperational;
    ExitGate(String gateId)
    {
        this.gateId=gateId;
        isOperational=true;
    }
    public Boolean isGateOperational()
    {
        return isOperational;
    }
    void processVehicleExit(IVehicle vehicle){
    //Get desired vehicle spot size
        //search for availble spot
        //create a ticket
    }

}
