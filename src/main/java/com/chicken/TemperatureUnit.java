package com.chicken;

public enum TemperatureUnit implements IMeasurable {

    CELSIUS {
        @Override
        public double convertToBaseUnit(double celsius) {
            // Base unit is Kelvin
            return celsius + 273.15;
        }

        @Override
        public double convertFromBaseUnit(double kelvin) {
            return kelvin - 273.15;
        }

        @Override
        public String getUnitName() { return "CELSIUS"; }
    },

    FAHRENHEIT {
        @Override
        public double convertToBaseUnit(double fahrenheit) {
            return (fahrenheit - 32.0) * 5.0 / 9.0 + 273.15;
        }

        @Override
        public double convertFromBaseUnit(double kelvin) {
            return (kelvin - 273.15) * 9.0 / 5.0 + 32.0;
        }

        @Override
        public String getUnitName() { return "FAHRENHEIT"; }
    },

    KELVIN {
        @Override
        public double convertToBaseUnit(double kelvin) {
            return kelvin;
        }

        @Override
        public double convertFromBaseUnit(double kelvin) {
            return kelvin;
        }

        @Override
        public String getUnitName() { return "KELVIN"; }
    };

    // Static so it is truly shared and initialized before any constant body runs
    private static final IMeasurable.SupportsArithmetic ARITHMETIC_SUPPORT = () -> false;

    @Override
    public double getConversionFactor() {
        return 1.0;
    }

    @Override
    public boolean supportsArithmetic() {
        return ARITHMETIC_SUPPORT.isSupported();
    }

    @Override
    public void validateOperationSupport(String operation) {
        throw new UnsupportedOperationException(
                "Temperature does not support " + operation + ". "
                        + "Temperature values represent points on a scale; "
                        + "arithmetic operations on absolute temperatures are not meaningful. "
                        + "Use conversion methods instead."
        );
    }
}