package observer.events;

import observer.ParkingEvent;

public class VehicleExitEvent implements ParkingEvent {

    private String vehicleNumber;

    public VehicleExitEvent(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    @Override
    public String getMessage() {

        return "Vehicle exited : " + vehicleNumber;

    }

}