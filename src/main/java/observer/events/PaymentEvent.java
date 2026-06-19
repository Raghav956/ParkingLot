package observer.events;

import observer.ParkingEvent;

public class PaymentEvent implements ParkingEvent {

    private boolean success;
    private int amount;

    public PaymentEvent(boolean success, int amount) {

        this.success = success;
        this.amount = amount;

    }

    @Override
    public String getMessage() {

        if(success)

            return "Payment Success : ₹" + amount;

        return "Payment Failed.";

    }

}