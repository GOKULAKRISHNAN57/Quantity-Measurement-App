package com.chicken;

public class Qunatity_Measurement_App {

    // Enum for Units
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Generic Quantity Class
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

            QuantityLength measurement = (QuantityLength) obj;

            return Double.compare(
                    this.toFeet(),
                    measurement.toFeet()
            ) == 0;
        }
    }

    // Generic Equality Method
    public static boolean checkEquality(
            double value1,
            LengthUnit unit1,
            double value2,
            LengthUnit unit2) {

        QuantityLength q1 = new QuantityLength(value1, unit1);
        QuantityLength q2 = new QuantityLength(value2, unit2);

        return q1.equals(q2);
    }

    public static void main(String[] args) {

        System.out.println("1 Feet == 1 Feet : " +
                checkEquality(1.0, LengthUnit.FEET,
                        1.0, LengthUnit.FEET));

        System.out.println("1 Feet == 12 Inch : " +
                checkEquality(1.0, LengthUnit.FEET,
                        12.0, LengthUnit.INCH));

        System.out.println("1 Inch == 1 Inch : " +
                checkEquality(1.0, LengthUnit.INCH,
                        1.0, LengthUnit.INCH));
    }
}
