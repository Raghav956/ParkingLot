package Pricing;

import features.Enums;
import tickets.Ticket;
import vehicle.IVehicle;

public class FlatRatePricingStrategy implements IPricingStrategy {

    @Override
    public int calculatePrice(Ticket ticket, IVehicle vehicle) {

        switch (vehicle.getvehicleType()) {

        case BIKE:
            return 50;

        case CAR:
            return 100;

        case BUS:
            return 200;

        default:
            return 0;
        }
    }
}