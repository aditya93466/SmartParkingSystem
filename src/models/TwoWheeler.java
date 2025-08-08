package models;

import java.time.Duration;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String owner, String num, String mobile) {
        super(owner, num, mobile);
    }

    @Override
    public double calculateFee(Duration duration) {
        return Math.max(duration.toHours(), 1) * 10;
    }
}
