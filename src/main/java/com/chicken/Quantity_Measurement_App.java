package com.chicken;

public class Quantity_Measurement_App {

    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {

            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return value * unit.getConversionFactor();
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj)
                return true;

            if (obj == null)
                return false;

            if (getClass() != obj.getClass())
                return false;

            QuantityLength other = (QuantityLength) obj;

            return Math.abs(
                    this.toFeet() - other.toFeet()
            ) < 0.0001;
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

        double valueInFeet =
                value * source.getConversionFactor();

        return valueInFeet /
                target.getConversionFactor();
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

        System.out.println(
                checkEquality(
                        1.0,
                        LengthUnit.YARD,
                        3.0,
                        LengthUnit.FEET));

        System.out.println(
                checkEquality(
                        1.0,
                        LengthUnit.CENTIMETER,
                        0.393701,
                        LengthUnit.INCH));
        System.out.println(
                convert(
                        1.0,
                        LengthUnit.FEET,
                        LengthUnit.INCH));

        System.out.println(
                convert(
                        3.0,
                        LengthUnit.YARD,
                        LengthUnit.FEET));

        System.out.println(
                convert(
                        36.0,
                        LengthUnit.INCH,
                        LengthUnit.YARD));

        System.out.println(
                convert(
                        1.0,
                        LengthUnit.CENTIMETER,
                        LengthUnit.INCH));
    }
}