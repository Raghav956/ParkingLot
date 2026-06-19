package Pricing;

import java.util.HashMap;

import features.Enums;
import tickets.Ticket;
import vehicle.IVehicle;

public class HourlyPricingStrategy implements IPricingStrategy {

    private static final HashMap<Enums.vehicle_Type, Integer> ratePerHour = new HashMap<>();

    static {
        ratePerHour.put(Enums.vehicle_Type.BIKE, 20);
        ratePerHour.put(Enums.vehicle_Type.CAR, 30);
        ratePerHour.put(Enums.vehicle_Type.BUS, 50);
    }

    @Override
    public int calculatePrice(Ticket ticket, IVehicle vehicle) {

        long hours = ticket.getRoundedParkingDurationInHours();

        return (int) hours * ratePerHour.get(vehicle.getvehicleType());
    }
}