package utils;

import exceptions.*;

public class Validator {
    public static void validateOwnerName(String name) throws Exception {
        if (!name.matches("^[A-Za-z ]+$")) {
            throw new Exception("Invalid owner name");
        }
    }

    public static void validateVehicleNumber(String number) throws InvalidVehicleNumberException {
        if (!number.matches("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$")) {
            throw new InvalidVehicleNumberException("Invalid vehicle number");
        }
    }

    public static void validateMobileNumber(String mobile) throws InvalidMobileNumberException {
        if (!mobile.matches("^[0-9]{10}$")) {
            throw new InvalidMobileNumberException("Invalid mobile number");
        }
    }
}
