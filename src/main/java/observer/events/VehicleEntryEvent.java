package observer.events;

import observer.ParkingEvent;

public class VehicleEntryEvent implements ParkingEvent {

    private String vehicleNumber;

    public VehicleEntryEvent(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    @Override
    public String getMessage() {

        return "Vehicle entered : " + vehicleNumber;

    }

}