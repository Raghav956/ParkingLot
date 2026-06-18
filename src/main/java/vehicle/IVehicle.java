package vehicle;

import Features.Enums;

public interface IVehicle {
    String getVehicleNumber();
    Enums.vehicle_Type getvehicleType();
    Enums.spot_Size getVehicleSpotSize();
}
