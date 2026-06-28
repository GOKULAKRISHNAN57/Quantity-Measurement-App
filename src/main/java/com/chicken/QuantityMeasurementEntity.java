package com.chicken;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QuantityMeasurementEntity {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final long          id;
    private final double        value1;
    private final String        unit1;
    private final double        value2;
    private final String        unit2;
    private final String        operation;
    private final String        result;
    private final LocalDateTime timestamp;

    public QuantityMeasurementEntity(
            long id,
            double value1, String unit1,
            double value2, String unit2,
            String operation,
            String result) {

        this.id        = id;
        this.value1    = value1;
        this.unit1     = unit1;
        this.value2    = value2;
        this.unit2     = unit2;
        this.operation = operation;
        this.result    = result;
        this.timestamp = LocalDateTime.now();
    }

    public long          getId()        { return id; }
    public double        getValue1()    { return value1; }
    public String        getUnit1()     { return unit1; }
    public double        getValue2()    { return value2; }
    public String        getUnit2()     { return unit2; }
    public String        getOperation() { return operation; }
    public String        getResult()    { return result; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format(
                "Entity[id=%d | %s %.2f %s  op=%-10s  result=%s | %s]",
                id,
                operation.equals("COMPARE") || operation.equals("CONVERT") ? "" : "",
                value1, unit1,
                operation,
                result,
                timestamp.format(FORMATTER)
        );
    }
}