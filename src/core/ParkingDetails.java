package core;

import models.Vehicle;
import java.time.LocalDateTime;

public class ParkingDetails {
    public Vehicle vehicle;
    public String slotNumber;
    public LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slotNumber) {
        this.vehicle = vehicle;
        this.slotNumber = slotNumber;
        this.entryTime = vehicle.getEntryTime();
    }
}
