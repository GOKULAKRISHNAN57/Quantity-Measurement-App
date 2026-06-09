package com.chicken;

public class Quantity_Measurement_App {

    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {

            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be finite");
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

        private double toFeet() {
            return value * unit.getConversionFactor();
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj)
                return true;

            if (obj == null || getClass() != obj.getClass())
                return false;

            QuantityLength other = (QuantityLength) obj;

            return Math.abs(
                    this.toFeet() - other.toFeet()
            ) < 0.0001;
        }

        // UC6 Addition Method
        public QuantityLength add(QuantityLength other) {

            if (other == null) {
                throw new IllegalArgumentException(
                        "Second operand cannot be null");
            }

            double firstInFeet = this.toFeet();
            double secondInFeet = other.toFeet();

            double sumInFeet = firstInFeet + secondInFeet;

            double resultValue =
                    sumInFeet / unit.getConversionFactor();

            return new QuantityLength(
                    resultValue,
                    this.unit
            );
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

        QuantityLength feet =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        QuantityLength inches =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCH);

        QuantityLength result =
                feet.add(inches);

        System.out.println(
                result.getValue() +
                        " " +
                        result.getUnit());
    }
}