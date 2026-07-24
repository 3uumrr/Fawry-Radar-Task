package service.fine;

import models.Fine;

import java.math.BigDecimal;
import java.util.Map;

public interface FineService {
    void addFine(Fine fine);
    Map<String, BigDecimal> getAllFinesWithTotalAmount();
}
