package com.chicken;

public class QuantityDTO {

    private double value;
    private String unitName;


    public QuantityDTO() {}

    public QuantityDTO(double value, String unitName) {
        this.value    = value;
        this.unitName = unitName;
    }


    public double getValue()              {
        return value;
    }
    public void   setValue(double value)  {
        this.value = value;
    }

    public String getUnitName()                  {
        return unitName;
    }
    public void   setUnitName(String unitName)   {
        this.unitName = unitName;
    }

    @Override
    public String toString() {
        return "QuantityDTO{" + "value=" + value + ", unitName='" + unitName + "'}";
    }
}