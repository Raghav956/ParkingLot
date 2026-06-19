package Pricing;

import java.util.HashMap;

import features.Enums;
import tickets.Ticket;
import vehicle.IVehicle;

public class MinutePricingStrategy implements IPricingStrategy {

    private static final HashMap<Enums.vehicle_Type, Integer> ratePerMinute = new HashMap<>();

    static {
        ratePerMinute.put(Enums.vehicle_Type.BIKE, 1);
        ratePerMinute.put(Enums.vehicle_Type.CAR, 2);
        ratePerMinute.put(Enums.vehicle_Type.BUS, 5);
    }

    @Override
    public int calculatePrice(Ticket ticket, IVehicle vehicle) {

        long minutes = ticket.getParkingDurationInMinutes();

        return (int) minutes * ratePerMinute.get(vehicle.getvehicleType());
    }
}