package models;

import java.time.Duration;

public class FourWheeler extends Vehicle {
    public FourWheeler(String owner, String num, String mobile) {
        super(owner, num, mobile);
    }

    @Override
    public double calculateFee(Duration duration) {
        return Math.max(duration.toHours(), 1) * 20;
    }
}
