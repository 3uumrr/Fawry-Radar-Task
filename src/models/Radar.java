package models;

import service.fine.FineService;
import service.rule.Rule;
import service.violation.ViolationService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Radar {
    private final List<Rule> rules;
    private final FineService fineService;
    private final ViolationService violationService;


    public Radar(List<Rule> rules, FineService fineService, ViolationService violationService) {
        this.rules = new ArrayList<>(rules);
        this.fineService = fineService;
        this.violationService = violationService;
    }

    public void addRule(Rule rule) {
        this.rules.add(rule);
    }

    public void recognizeVehicle(VehicleCaptureDetails vehicleCaptureDetails) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            rule.calculateViolation(vehicleCaptureDetails).ifPresent(violation -> {
                violations.add(violation);
                violationService.storeViolation(rule.getRuleName());
            });
        }

        if (!violations.isEmpty()) {
            Fine fine = new Fine(vehicleCaptureDetails.plateNumber(), violations);
            fineService.addFine(fine);
            System.out.println(fine.printTheFine());
        }
    }

    public Map<String, BigDecimal> getAllFines() {
        return fineService.getAllFinesWithTotalAmount();
    }

    public Map<String, Long> getViolatedRulesWithCount() {
        return violationService.getViolatedRulesWithCount();
    }
}
