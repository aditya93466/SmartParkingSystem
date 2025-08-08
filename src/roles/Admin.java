package roles;

import core.ParkingLot;

public class Admin implements Role {
    @Override
    public void accessSystem(ParkingLot lot) {
        lot.showCurrentlyParkedVehicles();
        lot.generateAdminReport();
    }
}
