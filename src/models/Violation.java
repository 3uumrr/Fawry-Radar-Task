package models;

import java.math.BigDecimal;

public class Violation {
    private final String ruleName;
    private final String violationDescription;
    private final BigDecimal violationFees;

    public Violation(String ruleName, String violationDescription, BigDecimal violationFees) {
        this.ruleName = ruleName;
        this.violationDescription = violationDescription;
        this.violationFees = violationFees;
    }


    public String getRuleName() {
        return ruleName;
    }


    public String getViolationDescription() {
        return violationDescription;
    }



    public BigDecimal getViolationFees() {
        return violationFees;
    }

}

