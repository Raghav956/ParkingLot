package observer.events;

import observer.ParkingEvent;

public class ParkingFullEvent implements ParkingEvent {

    @Override
    public String getMessage() {

        return "Parking Lot is FULL.";

    }

}