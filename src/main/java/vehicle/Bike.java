package vehicle;

import Features.Enums;

public class Bike implements IVehicle {
    private String vehicleNumber;
    static Enums.vehicle_Type vehicleType;
    public Bike(String vehicleNumber)
    {
        this.vehicleNumber=vehicleNumber;
        vehicleType= Enums.vehicle_Type.BIKE;
    }
    @Override
    public String getVehicleNumber() {
        return this.vehicleNumber;
    }

    @Override
    public Enums.vehicle_Type getvehicleType() {
        return vehicleType;
    }

    @Override
    public Enums.spot_Size getVehicleSpotSize() {
        return Enums.spot_Size.SMALL;
    }
}
