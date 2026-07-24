package service.rule;

import models.VehicleCaptureDetails;
import models.Violation;

import java.math.BigDecimal;
import java.util.Optional;

public class SeatbeltRule implements Rule {

    private final BigDecimal fee;

    public SeatbeltRule(BigDecimal fee) {
        this.fee = fee;
    }

    @Override
    public String getRuleName() {
        return "Seatbelt Rule";
    }

    @Override
    public Optional<Violation> calculateViolation(VehicleCaptureDetails vehicleCaptureDetails) {
        if (!vehicleCaptureDetails.isSeatbeltFastened()) {
            return Optional.of(new Violation(getRuleName(), "Seatbelt not fastned", fee));
        }

        return Optional.empty();
    }
}
