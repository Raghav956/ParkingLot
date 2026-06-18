package Pricing;

import java.util.HashMap;

import Features.Enums;

 interface IPricingStrategy {
    int calculatePrice(Enums.vehicle_Type vehicleType, int hours);
}
 public class PricingStrategy implements IPricingStrategy {

	    private static final HashMap<Enums.vehicle_Type, Integer> hourPerRate = new HashMap<>();

	    static {
	        hourPerRate.put(Enums.vehicle_Type.CAR, 30);
	        hourPerRate.put(Enums.vehicle_Type.BIKE, 20);
	        hourPerRate.put(Enums.vehicle_Type.BUS, 50);
	    }

	    @Override
	    public int calculatePrice(Enums.vehicle_Type vehicleType, int hours) {
	        return hourPerRate.get(vehicleType) * hours;
	    }
	}