package com.chicken;


public class Quantity_Measurement_App {

    // Generic convert — works for any IMeasurable unit type
    public static <U extends IMeasurable> double convert(
            double value, U source, U target) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (source == null || target == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        return target.convertFromBaseUnit(source.convertToBaseUnit(value));
    }

    // Generic checkEquality — works for any IMeasurable unit type
    public static <U extends IMeasurable> boolean checkEquality(
            double value1, U unit1,
            double value2, U unit2) {

        return new Quantity<>(value1, unit1)
                .equals(new Quantity<>(value2, unit2));
    }

    public static void main(String[] args) {

        Quantity<LengthUnit> oneFoot =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> twelveInches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        System.out.println("1 Foot == 12 Inches : "
                + oneFoot.equals(twelveInches));

        System.out.println("1 Foot to Inches : "
                + oneFoot.convertTo(LengthUnit.INCHES));

        System.out.println("1 Foot + 12 Inches (Feet) : "
                + oneFoot.add(twelveInches, LengthUnit.FEET));

        System.out.println("\n========== WEIGHT ==========");

        Quantity<WeightUnit> oneKg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> thousandGram =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        System.out.println("1 Kg == 1000 Gram : "
                + oneKg.equals(thousandGram));

        System.out.println("1 Kg + 1000 Gram (Kg) : "
                + oneKg.add(thousandGram, WeightUnit.KILOGRAM));
    }
}