package vehicle;

import features.Enums;

public class VehicleFactory {
    public static IVehicle createVehicle(Enums.vehicle_Type type, String number)
    {
        switch(type)

        {
        
            case CAR:
            {
                return new Car(number);
            }
            case BIKE:
            {
                return new Bike(number);
            }
            case BUS:
            {
                return new Bus(number);
            }
            default:
            {
            	throw new IllegalArgumentException("Unsupported vehicle type: " + type);
            }


        }
    }
}
