package observer.events;

import observer.ParkingEvent;

public class SpotAvailableEvent implements ParkingEvent {

    private String spotId;

    public SpotAvailableEvent(String spotId) {

        this.spotId = spotId;

    }

    @Override
    public String getMessage() {

        return "Parking Spot Available : " + spotId;

    }

}