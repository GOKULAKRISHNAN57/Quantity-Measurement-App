package com.chicken;


public interface QuantityMeasurementService {


    boolean compare(QuantityDTO dto1, QuantityDTO dto2);


    QuantityDTO convert(QuantityDTO source, String targetUnit);


    QuantityDTO add(QuantityDTO dto1, QuantityDTO dto2, String targetUnit);


    QuantityDTO subtract(QuantityDTO dto1, QuantityDTO dto2, String targetUnit);


    double divide(QuantityDTO dto1, QuantityDTO dto2);
}