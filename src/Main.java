import enums.CarType;
import models.VehicleCaptureDetails;
import models.Radar;
import service.fine.FineService;
import service.fine.FineServiceImpl;
import service.rule.Rule;
import service.rule.SeatbeltRule;
import service.rule.SpeedRule;
import service.violation.ViolationService;
import service.violation.ViolationServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        FineService fineService = new FineServiceImpl();
        ViolationService violationService = new ViolationServiceImpl();

        // Create Rules
        List<Rule> rules = new ArrayList<>();
        rules.add(new SpeedRule(CarType.TRUCK, 60, new BigDecimal("400")));
        rules.add(new SpeedRule(CarType.PRIVATE, 80, new BigDecimal("300")));
        rules.add(new SeatbeltRule(new BigDecimal("100")));

        // Create Radar
        Radar radar = new Radar(rules, fineService, violationService);


        // Radar Capture Vehicles
        VehicleCaptureDetails car1 = new VehicleCaptureDetails("ABC1234", LocalDateTime.now(), CarType.PRIVATE, 94, false);
        VehicleCaptureDetails truck1 = new VehicleCaptureDetails("DGS5678", LocalDateTime.now(), CarType.TRUCK, 75, true);
        VehicleCaptureDetails bus1 = new VehicleCaptureDetails("GSF2345", LocalDateTime.now(), CarType.BUS, 50, false);
        VehicleCaptureDetails bus2 = new VehicleCaptureDetails("KFJ1834", LocalDateTime.now(), CarType.BUS, 40, true);


        //  Radar Recognize Violations
        radar.recognizeVehicle(car1);
        radar.recognizeVehicle(truck1);
        radar.recognizeVehicle(bus1);
        radar.recognizeVehicle(bus2);




        // Print All Fines
        System.out.println("all fines");
        Map<String, BigDecimal> finesSummary = radar.getAllFines();
        finesSummary.forEach((plateNumber, totalAmount) ->
                System.out.println("Plate Number = " + plateNumber + " With Total Amount: " + totalAmount + " EGP")
        );


        System.out.println("---------------------------------------");

        System.out.println("all violated rules");
        Map<String, Long> violatedRulesCount = radar.getViolatedRulesWithCount();
        violatedRulesCount.forEach((ruleName, count) ->
                System.out.println("Rule = " + ruleName + " With Violation Count: " + count)
        );
    }
}