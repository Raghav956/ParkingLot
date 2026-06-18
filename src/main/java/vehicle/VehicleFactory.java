package vehicle;

import Features.Enums;

public class VehicleFactory {
    static IVehicle createVehicle(Enums.vehicle_Type type, String number)
    {
        switch(type)

        {
            case Enums.vehicle_Type.CAR:
            {
                return new Car(number);
            }
            case Enums.vehicle_Type.BIKE:
            {
                return new Bike(number);
            }
            case Enums.vehicle_Type.BUS:
            {
                return new Bus(number);
            }
            default:
            {
                return null;
            }


        }
    }
}
