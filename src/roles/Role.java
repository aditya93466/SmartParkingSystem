package roles;

import core.ParkingLot;

public interface Role {
    void accessSystem(ParkingLot lot) throws Exception;
}
