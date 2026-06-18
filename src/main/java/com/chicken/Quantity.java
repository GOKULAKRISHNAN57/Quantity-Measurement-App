package com.chicken;

public class Quantity<U extends IMeasurable> {

    private static final double EPSILON = 0.0001;

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {

        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid value");
        }

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    public Quantity<U> add(Quantity<U> other) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        return add(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        return subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        double totalBase =
                this.getValueInBaseUnit()
                        - other.getValueInBaseUnit();

        double result =
                targetUnit.convertFromBaseUnit(totalBase);

        return new Quantity<>(result, targetUnit);
    }

    public double divide(Quantity<U> other) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        double divisor = other.getValueInBaseUnit();

        if (Math.abs(divisor) < EPSILON) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return this.getValueInBaseUnit() / divisor;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    private double getValueInBaseUnit() {
        return unit.convertToBaseUnit(value);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Quantity<?> other)) return false;

        // Prevent cross-category comparison (e.g. LengthUnit vs WeightUnit)
        if (this.unit.getClass() != other.unit.getClass()) return false;

        return Math.abs(
                this.getValueInBaseUnit() - other.getValueInBaseUnit()
        ) < EPSILON;
    }

    public Quantity<U> convertTo(U targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        double baseValue = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(baseValue);
        return new Quantity<>(converted, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        double totalBase =
                this.getValueInBaseUnit()
                        + other.getValueInBaseUnit();

        double result =
                targetUnit.convertFromBaseUnit(totalBase);

        return new Quantity<>(result, targetUnit);
    }

    @Override
    public String toString() {
        return "Quantity{value=" + value + ", unit=" + unit + '}';
    }
}