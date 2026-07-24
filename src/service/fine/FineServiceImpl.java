package service.fine;

import models.Fine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FineServiceImpl implements FineService {
    private final List<Fine> fines = new ArrayList<>();

    @Override
    public void addFine(Fine fine) {
        fines.add(fine);
    }


    @Override
    public Map<String, BigDecimal> getAllFinesWithTotalAmount() {
        Map<String, BigDecimal> totalAmountByPlate = new LinkedHashMap<>();
        for (Fine fine : fines) {
            totalAmountByPlate.merge(fine.getPlateNumber(), fine.getTotalAmount(), BigDecimal::add);
        }
        return totalAmountByPlate;
    }
}
