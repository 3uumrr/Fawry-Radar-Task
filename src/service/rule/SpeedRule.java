package service.rule;

import enums.CarType;
import models.VehicleCaptureDetails;
import models.Violation;

import java.math.BigDecimal;
import java.util.Optional;

public class SpeedRule implements Rule {

    private final int speedLimit;
    private final CarType carType;
    private final BigDecimal fee;

    public SpeedRule(CarType carType, int speedLimit, BigDecimal fee) {
        this.carType = carType;
        this.speedLimit = speedLimit;
        this.fee = fee;
    }

    @Override
    public String getRuleName() {
        return "Speed Limit With Rule " + carType + "";
    }

    @Override
    public Optional<Violation> calculateViolation(VehicleCaptureDetails vehicleCaptureDetails) {
        if (vehicleCaptureDetails.carType() == this.carType && vehicleCaptureDetails.speed() > speedLimit) {
            int vehicleSpeed = vehicleCaptureDetails.speed();

            String violationDescription = "speed of " + vehicleSpeed + " exceeded max allowed " + speedLimit;

            return Optional.of(new Violation(getRuleName(), violationDescription, fee));
        }

        return Optional.empty();
    }
}
