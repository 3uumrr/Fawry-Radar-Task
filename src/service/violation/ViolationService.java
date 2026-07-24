package service.violation;

import models.Violation;

import java.util.Map;

public interface ViolationService {
    void storeViolation(String ruleName);
    Map<String, Long> getViolatedRulesWithCount();
}
