package service.rule;

import models.VehicleCaptureDetails;
import models.Violation;

import java.util.Optional;

public interface Rule {
    String getRuleName();
    Optional<Violation> calculateViolation(VehicleCaptureDetails vehicleCaptureDetails);
}
