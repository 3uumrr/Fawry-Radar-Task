package service.violation;

import models.Violation;

import java.util.*;

public class ViolationServiceImpl implements ViolationService {
    private final Map<String, Long> ruleViolationCounts = new LinkedHashMap<>();

    @Override
    public void storeViolation(String ruleName) {
        ruleViolationCounts.merge(ruleName, 1L, Long::sum);
    }



    @Override
    public Map<String, Long> getViolatedRulesWithCount() {
        return ruleViolationCounts;
    }
}
