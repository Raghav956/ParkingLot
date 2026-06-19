package Pricing;

import tickets.Ticket;
import vehicle.IVehicle;

public interface IPricingStrategy {
    int calculatePrice(Ticket ticket, IVehicle vehicle);
}