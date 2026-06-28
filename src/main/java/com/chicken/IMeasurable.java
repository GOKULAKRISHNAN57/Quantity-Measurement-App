package com.chicken;

public interface IMeasurable {

    // ── Functional interface ──────────────────────────────────────────────────

    @FunctionalInterface
    interface SupportsArithmetic {
        boolean isSupported();
    }

    // ── Default lambda: all units support arithmetic unless overridden ─────────
    SupportsArithmetic supportsArithmetic = () -> true;

    // ── Mandatory conversion methods ──────────────────────────────────────────

    String getUnitName();

    double getConversionFactor();

    double convertToBaseUnit(double value);

    double convertFromBaseUnit(double baseValue);

    // ── Default: arithmetic support query ─────────────────────────────────────

    default boolean supportsArithmetic() {
        return supportsArithmetic.isSupported();
    }

    // ── Default: validate before arithmetic (no-op; override to restrict) ─────

    default void validateOperationSupport(String operation) {
        // Default: all operations allowed.
        // TemperatureUnit overrides this to throw UnsupportedOperationException.
    }
}