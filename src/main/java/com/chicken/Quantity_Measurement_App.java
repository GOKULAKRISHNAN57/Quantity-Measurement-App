package com.chicken;

public class Quantity_Measurement_App {

    public static class QuantityLength {

        private static final double EPSILON = 0.0001;

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {

            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }

            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        public double getValue() {
            return value;
        }

        public LengthUnit getUnit() {
            return unit;
        }

        private double getValueInBaseUnit() {
            return unit.convertToBaseUnit(value);
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) {
                return true;
            }

            if (!(obj instanceof QuantityLength other)) {
                return false;
            }

            return Math.abs(
                    this.getValueInBaseUnit()
                            - other.getValueInBaseUnit()
            ) < EPSILON;
        }

        public QuantityLength convertTo(LengthUnit targetUnit) {

            double baseValue =
                    unit.convertToBaseUnit(value);

            double convertedValue =
                    targetUnit.convertFromBaseUnit(baseValue);

            return new QuantityLength(
                    convertedValue,
                    targetUnit
            );
        }

        public QuantityLength add(
                QuantityLength other,
                LengthUnit targetUnit) {

            double totalBaseValue =
                    this.getValueInBaseUnit()
                            + other.getValueInBaseUnit();

            double result =
                    targetUnit.convertFromBaseUnit(totalBaseValue);

            return new QuantityLength(
                    result,
                    targetUnit
            );
        }

        @Override
        public String toString() {
            return "QuantityLength{" +
                    "value=" + value +
                    ", unit=" + unit +
                    '}';
        }
    }

    public static double convert(
            double value,
            LengthUnit source,
            LengthUnit target) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(
                    "Value must be finite");
        }

        if (source == null || target == null) {
            throw new IllegalArgumentException(
                    "Unit cannot be null");
        }

        double baseValue =
                source.convertToBaseUnit(value);

        return target.convertFromBaseUnit(baseValue);
    }

    public static boolean checkEquality(
            double value1,
            LengthUnit unit1,
            double value2,
            LengthUnit unit2) {

        QuantityLength q1 =
                new QuantityLength(value1, unit1);

        QuantityLength q2 =
                new QuantityLength(value2, unit2);

        return q1.equals(q2);
    }

    public static void main(String[] args) {

        QuantityLength oneFoot =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength twelveInches =
                new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength oneYard =
                new QuantityLength(1.0, LengthUnit.YARD);

        System.out.println(
                "1 Foot == 12 Inches : "
                        + oneFoot.equals(twelveInches)
        );

        System.out.println(
                "1 Foot to Inches : "
                        + oneFoot.convertTo(
                        LengthUnit.INCHES)
        );

        System.out.println(
                "1 Yard == 3 Feet : "
                        + oneYard.equals(
                        new QuantityLength(
                                3.0,
                                LengthUnit.FEET))
        );

        System.out.println(
                "1 Foot + 12 Inches (Feet) : "
                        + oneFoot.add(
                        twelveInches,
                        LengthUnit.FEET)
        );

        System.out.println(
                "1 Foot + 12 Inches (Yards) : "
                        + oneFoot.add(
                        twelveInches,
                        LengthUnit.YARD)
        );

        System.out.println(
                "30.48 cm to Feet : "
                        + convert(
                        30.48,
                        LengthUnit.CENTIMETER,
                        LengthUnit.FEET)
        );
    }
}