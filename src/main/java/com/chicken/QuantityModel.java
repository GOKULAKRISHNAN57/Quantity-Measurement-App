package com.chicken;

public class QuantityModel {

    private double      value;
    private IMeasurable unit;
    private String      unitName;

    public QuantityModel() {}

    public QuantityModel(double value, IMeasurable unit) {
        this.value    = value;
        this.unit     = unit;
        this.unitName = unit.getUnitName();
    }

    public static QuantityModel fromDTO(QuantityDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("QuantityDTO cannot be null");
        }

        String name = dto.getUnitName() == null
                ? ""
                : dto.getUnitName().toUpperCase().trim();

        IMeasurable unit = resolveUnit(name);
        return new QuantityModel(dto.getValue(), unit);
    }

    private static IMeasurable resolveUnit(String name) {

        for (LengthUnit u      : LengthUnit.values())      { if (u.name().equalsIgnoreCase(name)) return u; }
        for (WeightUnit u      : WeightUnit.values())      { if (u.name().equalsIgnoreCase(name)) return u; }
        for (VolumeUnit u      : VolumeUnit.values())      { if (u.name().equalsIgnoreCase(name)) return u; }
        for (TemperatureUnit u : TemperatureUnit.values()) { if (u.name().equalsIgnoreCase(name)) return u; }

        throw new IllegalArgumentException(
                "Unknown unit: '" + name + "'. "
                + "Supported: FEET, INCHES, YARD, CENTIMETER, "
                + "KILOGRAM, GRAM, POUND, "
                + "LITRE, MILLILITRE, GALLON, "
                + "CELSIUS, FAHRENHEIT, KELVIN"
        );
    }

    public double getValue(){
        return value;
    }
    public void  setValue(double value){
        this.value = value;
    }

    public IMeasurable getUnit(){
        return unit;
    }
    public void setUnit(IMeasurable unit) {
        this.unit = unit;
        this.unitName = unit == null ? null : unit.getUnitName();
    }

    public String getUnitName(){
        return unitName;
    }

    public QuantityDTO toDTO() {

        return new QuantityDTO(value, unitName);
    }

    @Override
    public String toString() {

        return "QuantityModel{value=" + value + ", unit=" + unitName + '}';
    }
}