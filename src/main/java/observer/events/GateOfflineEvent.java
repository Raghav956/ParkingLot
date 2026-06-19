package observer.events;

import observer.ParkingEvent;

public class GateOfflineEvent implements ParkingEvent {

    private String gateId;

    public GateOfflineEvent(String gateId) {

        this.gateId = gateId;

    }

    @Override
    public String getMessage() {

        return "Gate Offline : " + gateId;

    }

}