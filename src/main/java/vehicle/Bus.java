package vehicle;

import features.Enums;

public class Bus implements IVehicle {
    private String vehicleNumber;
    static Enums.vehicle_Type vehicleType;
    public Bus(String vehicleNumber)
    {
        this.vehicleNumber=vehicleNumber;
        vehicleType= Enums.vehicle_Type.BUS;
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
        return Enums.spot_Size.LARGE;
    }
}
