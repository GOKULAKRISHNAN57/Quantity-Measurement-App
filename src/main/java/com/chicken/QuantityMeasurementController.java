package com.chicken;

public class QuantityMeasurementController {

    private final QuantityMeasurementService service;

    public QuantityMeasurementController(QuantityMeasurementService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        this.service = service;
    }

    public boolean compare(QuantityDTO dto1, QuantityDTO dto2) {
        try {
            boolean result = service.compare(dto1, dto2);
            System.out.printf("COMPARE  %6.2f %-12s == %6.2f %-12s → %s%n",
                    dto1.getValue(), dto1.getUnitName(),
                    dto2.getValue(), dto2.getUnitName(),
                    result);
            return result;
        }
        catch (Exception e) {
            System.out.println("COMPARE  ERROR: " + e.getMessage());
            return false;
        }
    }


    public QuantityDTO convert(QuantityDTO source, String targetUnit) {
        try {
            QuantityDTO result = service.convert(source, targetUnit);
            System.out.printf("CONVERT  %6.2f %-12s → %s%n",
                    source.getValue(), source.getUnitName(),
                    result);
            return result;
        } catch (Exception e) {
            System.out.println("CONVERT  ERROR: " + e.getMessage());
            return null;
        }
    }

    public QuantityDTO add(QuantityDTO dto1, QuantityDTO dto2, String targetUnit) {
        try {
            QuantityDTO result = service.add(dto1, dto2, targetUnit);
            System.out.printf("ADD      %6.2f %-12s + %6.2f %-12s → %s%n",
                    dto1.getValue(), dto1.getUnitName(),
                    dto2.getValue(), dto2.getUnitName(),
                    result);
            return result;
        } catch (UnsupportedOperationException e) {
            System.out.println("ADD      UNSUPPORTED: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("ADD      ERROR: " + e.getMessage());
            return null;
        }
    }

    public QuantityDTO subtract(QuantityDTO dto1, QuantityDTO dto2, String targetUnit) {
        try {
            QuantityDTO result = service.subtract(dto1, dto2, targetUnit);
            System.out.printf("SUBTRACT %6.2f %-12s - %6.2f %-12s → %s%n",
                    dto1.getValue(), dto1.getUnitName(),
                    dto2.getValue(), dto2.getUnitName(),
                    result);
            return result;
        } catch (UnsupportedOperationException e) {
            System.out.println("SUBTRACT UNSUPPORTED: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("SUBTRACT ERROR: " + e.getMessage());
            return null;
        }

    }
    public double divide(QuantityDTO dto1, QuantityDTO dto2) {
        try {
            double result = service.divide(dto1, dto2);
            System.out.printf("DIVIDE   %6.2f %-12s / %6.2f %-12s → %.4f%n",
                    dto1.getValue(), dto1.getUnitName(),
                    dto2.getValue(), dto2.getUnitName(),
                    result);
            return result;
        } catch (UnsupportedOperationException e) {
            System.out.println("DIVIDE   UNSUPPORTED: " + e.getMessage());
            return Double.NaN;
        } catch (ArithmeticException e) {
            System.out.println("DIVIDE   ERROR: " + e.getMessage());
            return Double.NaN;
        } catch (Exception e) {
            System.out.println("DIVIDE   ERROR: " + e.getMessage());
            return Double.NaN;
        }
    }


    public void printAllRecords(QuantityMeasurementRepository repository) {
        System.out.println("\n========== SAVED RECORDS ==========");
        if (repository.count() == 0) {
            System.out.println("(no records saved yet)");
            return;
        }
        repository.findAll().forEach(System.out::println);
        System.out.println("Total records: " + repository.count());
    }
}