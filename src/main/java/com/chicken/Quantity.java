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
        this.unit  = unit;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public double getValue() { return value; }

    public U getUnit() { return unit; }

    // ── Internal helpers ──────────────────────────────────────────────────────

    private double getValueInBaseUnit() {
        return unit.convertToBaseUnit(value);
    }

    private void validateArithmeticOperands(Quantity<U> other, String operation) {
        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
        // Delegate to the unit; TemperatureUnit will throw here
        this.unit.validateOperationSupport(operation);
    }

    // ── Arithmetic ────────────────────────────────────────────────────────────

    public Quantity<U> add(Quantity<U> other) {
        validateArithmeticOperands(other, "addition");
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        // Validate BEFORE computing (catches temperature)
        this.unit.validateOperationSupport("addition");

        double totalBase = this.getValueInBaseUnit() + other.getValueInBaseUnit();
        double result    = targetUnit.convertFromBaseUnit(totalBase);
        return new Quantity<>(result, targetUnit);
    }

    public Quantity<U> subtract(Quantity<U> other) {
        validateArithmeticOperands(other, "subtraction");
        return subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.unit.validateOperationSupport("subtraction");

        double diffBase = this.getValueInBaseUnit() - other.getValueInBaseUnit();
        double result   = targetUnit.convertFromBaseUnit(diffBase);
        return new Quantity<>(result, targetUnit);
    }

    public double divide(Quantity<U> other) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        this.unit.validateOperationSupport("division");

        double divisor = other.getValueInBaseUnit();
        if (Math.abs(divisor) < EPSILON) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return this.getValueInBaseUnit() / divisor;
    }

    // ── Conversion ────────────────────────────────────────────────────────────

    public Quantity<U> convertTo(U targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        double baseValue = unit.convertToBaseUnit(value);
        double converted = targetUnit.convertFromBaseUnit(baseValue);
        return new Quantity<>(converted, targetUnit);
    }

    // ── Equality ──────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Quantity<?> other)) return false;

        // Prevent cross-category comparison (LengthUnit vs WeightUnit, etc.)
        // Use getDeclaringClass() so that enum constants with anonymous bodies
        // (e.g. TemperatureUnit.CELSIUS, FAHRENHEIT, KELVIN) are treated as the
        // same category rather than being rejected as different anonymous subclasses.
        Class<?> thisCategory  = this.unit  instanceof Enum<?>
                ? ((Enum<?>) this.unit).getDeclaringClass()
                : this.unit.getClass();
        Class<?> otherCategory = other.unit instanceof Enum<?>
                ? ((Enum<?>) other.unit).getDeclaringClass()
                : other.unit.getClass();

        if (thisCategory != otherCategory) return false;

        return Math.abs(
                this.getValueInBaseUnit() - other.getValueInBaseUnit()
        ) < EPSILON;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(Math.round(getValueInBaseUnit() / EPSILON) * EPSILON);
    }

    @Override
    public String toString() {
        return "Quantity{value=" + value + ", unit=" + unit + '}';
    }
}