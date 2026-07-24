package models;

import enums.CarType;
import java.time.LocalDateTime;

public record VehicleCaptureDetails(
    String plateNumber,
    LocalDateTime date,
    CarType carType,
    int speed,
    boolean isSeatbeltFastened
) {}

