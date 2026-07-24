package models;

import java.math.BigDecimal;
import java.util.List;

public class Fine{
    private final String plateNumber;
    private final List<Violation> violations;

    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
    }

    public String printTheFine() {
        StringBuilder finalReceipt = new StringBuilder();
        finalReceipt.append("Traffic fine for car ").append(plateNumber)
                .append("\nTotal amount: ").append(calculateTotalAmount())
                .append(" EGP\nViolations:");
        for (Violation violation : violations) {
            finalReceipt.append("\n- ").append(violation.getViolationDescription())
                    .append(" : ").append(violation.getViolationFees())
                    .append(" EGP");
        }
        finalReceipt.append("\n ------------------------------------------- \n");
        return finalReceipt.toString();
    }

    private BigDecimal calculateTotalAmount() {
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Violation v : violations) {
            totalAmount = totalAmount.add(v.getViolationFees());
        }

        return totalAmount;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public BigDecimal getTotalAmount() {
        return calculateTotalAmount();
    }
}
