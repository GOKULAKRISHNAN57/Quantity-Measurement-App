package com.chicken;

import org.junit.jupiter.api.Test;

import static com.chicken.TemperatureUnit.*;
import static org.junit.jupiter.api.Assertions.*;

class UC14_TemperatureTest {

    private static final double EPSILON = 0.001;

    @Test
    void testTemperatureEquality_CelsiusToCelsius_SameValue() {
        assertTrue(
                new Quantity<>(0.0, CELSIUS)
                        .equals(new Quantity<>(0.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureEquality_FahrenheitToFahrenheit_SameValue() {
        assertTrue(
                new Quantity<>(32.0, FAHRENHEIT)
                        .equals(new Quantity<>(32.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureEquality_KelvinToKelvin_SameValue() {
        assertTrue(
                new Quantity<>(273.15, KELVIN)
                        .equals(new Quantity<>(273.15, KELVIN))
        );
    }
    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_0Celsius32Fahrenheit() {
        assertTrue(
                new Quantity<>(0.0, CELSIUS)
                        .equals(new Quantity<>(32.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_100Celsius212Fahrenheit() {
        assertTrue(
                new Quantity<>(100.0, CELSIUS)
                        .equals(new Quantity<>(212.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_Negative40Equal() {
        // -40 is the point where Celsius and Fahrenheit scales coincide
        assertTrue(
                new Quantity<>(-40.0, CELSIUS)
                        .equals(new Quantity<>(-40.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureEquality_CelsiusToKelvin_0CelsiusIs273_15Kelvin() {
        assertTrue(
                new Quantity<>(0.0, CELSIUS)
                        .equals(new Quantity<>(273.15, KELVIN))
        );
    }

    @Test
    void testTemperatureEquality_CelsiusToKelvin_100CelsiusIs373_15Kelvin() {
        assertTrue(
                new Quantity<>(100.0, CELSIUS)
                        .equals(new Quantity<>(373.15, KELVIN))
        );
    }

    @Test
    void testTemperatureEquality_KelvinToCelsius_273_15KelvinIs0Celsius() {
        assertTrue(
                new Quantity<>(273.15, KELVIN)
                        .equals(new Quantity<>(0.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureEquality_FahrenheitToKelvin_32FahrenheitIs273_15Kelvin() {
        assertTrue(
                new Quantity<>(32.0, FAHRENHEIT)
                        .equals(new Quantity<>(273.15, KELVIN))
        );
    }

    @Test
    void testTemperatureEquality_50CelsiusIs122Fahrenheit() {
        assertTrue(
                new Quantity<>(50.0, CELSIUS)
                        .equals(new Quantity<>(122.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureEquality_ReflexiveProperty() {
        Quantity<TemperatureUnit> q = new Quantity<>(100.0, CELSIUS);
        assertTrue(q.equals(q));
    }

    @Test
    void testTemperatureEquality_SymmetricProperty() {
        Quantity<TemperatureUnit> a = new Quantity<>(0.0,  CELSIUS);
        Quantity<TemperatureUnit> b = new Quantity<>(32.0, FAHRENHEIT);
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));
    }

    @Test
    void testTemperatureEquality_TransitiveProperty() {
        // A = 0°C, B = 32°F, C = 273.15 K  →  all represent the same temperature
        Quantity<TemperatureUnit> a = new Quantity<>(0.0,    CELSIUS);
        Quantity<TemperatureUnit> b = new Quantity<>(32.0,   FAHRENHEIT);
        Quantity<TemperatureUnit> c = new Quantity<>(273.15, KELVIN);
        assertTrue(a.equals(b));
        assertTrue(b.equals(c));
        assertTrue(a.equals(c));
    }

    @Test
    void testTemperatureEquality_DifferentValues_NotEqual() {
        assertFalse(
                new Quantity<>(50.0,  CELSIUS)
                        .equals(new Quantity<>(100.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureEquality_NullComparison_ReturnsFalse() {
        assertFalse(new Quantity<>(0.0, CELSIUS).equals(null));
    }


    @Test
    void testTemperatureConversion_CelsiusToFahrenheit_0() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(0.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(32.0, result.getValue(), EPSILON);
        assertEquals(FAHRENHEIT, result.getUnit());
    }

    @Test
    void testTemperatureConversion_CelsiusToFahrenheit_100() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(100.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(212.0, result.getValue(), EPSILON);
        assertEquals(FAHRENHEIT, result.getUnit());
    }

    @Test
    void testTemperatureConversion_CelsiusToFahrenheit_Negative40() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(-40.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(-40.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_FahrenheitToCelsius_32() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(32.0, FAHRENHEIT).convertTo(CELSIUS);
        assertEquals(0.0, result.getValue(), EPSILON);
        assertEquals(CELSIUS, result.getUnit());
    }

    @Test
    void testTemperatureConversion_FahrenheitToCelsius_212() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(212.0, FAHRENHEIT).convertTo(CELSIUS);
        assertEquals(100.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_CelsiusToKelvin_0() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(0.0, CELSIUS).convertTo(KELVIN);
        assertEquals(273.15, result.getValue(), EPSILON);
        assertEquals(KELVIN, result.getUnit());
    }

    @Test
    void testTemperatureConversion_KelvinToCelsius_273_15() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(273.15, KELVIN).convertTo(CELSIUS);
        assertEquals(0.0, result.getValue(), EPSILON);
        assertEquals(CELSIUS, result.getUnit());
    }

    @Test
    void testTemperatureConversion_FahrenheitToKelvin_32() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(32.0, FAHRENHEIT).convertTo(KELVIN);
        assertEquals(273.15, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_KelvinToFahrenheit_273_15() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(273.15, KELVIN).convertTo(FAHRENHEIT);
        assertEquals(32.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_SameUnit_ReturnsUnchangedValue() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(100.0, CELSIUS).convertTo(CELSIUS);
        assertEquals(100.0, result.getValue(), EPSILON);
        assertEquals(CELSIUS, result.getUnit());
    }

    @Test
    void testTemperatureConversion_RoundTrip_CelsiusToFahrenheitAndBack() {
        double original = 37.0;   // body temperature
        double fahrenheit = new Quantity<>(original, CELSIUS).convertTo(FAHRENHEIT).getValue();
        double backToCelsius = new Quantity<>(fahrenheit, FAHRENHEIT).convertTo(CELSIUS).getValue();
        assertEquals(original, backToCelsius, EPSILON);
    }

    @Test
    void testTemperatureConversion_RoundTrip_CelsiusToKelvinAndBack() {
        double original = -10.0;
        double kelvin = new Quantity<>(original, CELSIUS).convertTo(KELVIN).getValue();
        double backToCelsius = new Quantity<>(kelvin, KELVIN).convertTo(CELSIUS).getValue();
        assertEquals(original, backToCelsius, EPSILON);
    }

    @Test
    void testTemperatureConversion_NegativeValues() {
        // -20°C = -4°F
        Quantity<TemperatureUnit> result =
                new Quantity<>(-20.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(-4.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_LargeValue() {
        // 1000°C to Fahrenheit
        Quantity<TemperatureUnit> result =
                new Quantity<>(1000.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(1832.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_AbsoluteZero_CelsiusToKelvin() {
        Quantity<TemperatureUnit> result =
                new Quantity<>(-273.15, CELSIUS).convertTo(KELVIN);
        assertEquals(0.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversion_AbsoluteZero_CelsiusToFahrenheit() {
        // -273.15°C = -459.67°F
        Quantity<TemperatureUnit> result =
                new Quantity<>(-273.15, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(-459.67, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureUnsupportedOperation_Add_NoTargetUnit() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .add(new Quantity<>(50.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_Add_WithTargetUnit() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .add(new Quantity<>(50.0, CELSIUS), CELSIUS)
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_Subtract_NoTargetUnit() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .subtract(new Quantity<>(50.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_Subtract_WithTargetUnit() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .subtract(new Quantity<>(50.0, CELSIUS), CELSIUS)
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_Divide() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .divide(new Quantity<>(50.0, CELSIUS))
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_Add_Fahrenheit() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(212.0, FAHRENHEIT)
                        .add(new Quantity<>(32.0, FAHRENHEIT))
        );
    }

    @Test
    void testTemperatureUnsupportedOperation_ErrorMessage_ContainsOperation() {
        UnsupportedOperationException ex = assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .add(new Quantity<>(50.0, CELSIUS))
        );
        assertTrue(ex.getMessage().toLowerCase().contains("addition"),
                "Error message should mention 'addition'");
    }

    @Test
    void testTemperatureUnsupportedOperation_DivideErrorMessage() {
        UnsupportedOperationException ex = assertThrows(
                UnsupportedOperationException.class,
                () -> new Quantity<>(100.0, CELSIUS)
                        .divide(new Quantity<>(50.0, CELSIUS))
        );
        assertNotNull(ex.getMessage());
        assertFalse(ex.getMessage().isBlank());
    }

    @Test
    void testTemperatureValidateOperationSupport_ThrowsDirectly() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> CELSIUS.validateOperationSupport("addition")
        );
    }

    @Test
    void testTemperatureValidateOperationSupport_SubtractDirectly() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> FAHRENHEIT.validateOperationSupport("subtraction")
        );
    }

    @Test
    void testTemperatureValidateOperationSupport_DivideDirectly() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> KELVIN.validateOperationSupport("division")
        );
    }

    @Test
    void testTemperatureVsLengthIncompatibility() {
        assertFalse(
                new Quantity<>(100.0, CELSIUS)
                        .equals(new Quantity<>(100.0, LengthUnit.FEET))
        );
    }

    @Test
    void testTemperatureVsWeightIncompatibility() {
        assertFalse(
                new Quantity<>(50.0, CELSIUS)
                        .equals(new Quantity<>(50.0, WeightUnit.KILOGRAM))
        );
    }

    @Test
    void testTemperatureVsVolumeIncompatibility() {
        assertFalse(
                new Quantity<>(25.0, CELSIUS)
                        .equals(new Quantity<>(25.0, VolumeUnit.LITRE))
        );
    }

    @Test
    void testOperationSupportMethods_TemperatureCelsius_ReturnsFalse() {
        assertFalse(CELSIUS.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_TemperatureFahrenheit_ReturnsFalse() {
        assertFalse(FAHRENHEIT.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_TemperatureKelvin_ReturnsFalse() {
        assertFalse(KELVIN.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_LengthUnit_ReturnsTrue() {
        // LengthUnit inherits the default true from IMeasurable
        assertTrue(LengthUnit.FEET.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_WeightUnit_ReturnsTrue() {
        assertTrue(WeightUnit.KILOGRAM.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_VolumeUnit_ReturnsTrue() {
        assertTrue(VolumeUnit.LITRE.supportsArithmetic());
    }

    @Test
    void testTemperatureNullUnitValidation() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Quantity<>(100.0, (TemperatureUnit) null)
        );
    }

    @Test
    void testTemperatureNullOperandValidation_InComparison() {
        assertFalse(new Quantity<>(0.0, CELSIUS).equals(null));
    }

    @Test
    void testTemperatureNullTargetUnit_InConvertTo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Quantity<>(0.0, CELSIUS).convertTo(null)
        );
    }

    @Test
    void testTemperatureUnit_AllConstantsAccessible() {
        assertNotNull(CELSIUS);
        assertNotNull(FAHRENHEIT);
        assertNotNull(KELVIN);
    }

    @Test
    void testTemperatureUnit_GetUnitName() {
        assertEquals("CELSIUS",    CELSIUS.getUnitName());
        assertEquals("FAHRENHEIT", FAHRENHEIT.getUnitName());
        assertEquals("KELVIN",     KELVIN.getUnitName());
    }

    @Test
    void testTemperatureEnumImplementsIMeasurable() {
        assertTrue(CELSIUS    instanceof IMeasurable);
        assertTrue(FAHRENHEIT instanceof IMeasurable);
        assertTrue(KELVIN     instanceof IMeasurable);
    }

    @Test
    void testIMeasurableInterface_Evolution_LengthBackwardCompatible() {
        Quantity<LengthUnit> feet   = new Quantity<>(1.0,  LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCHES);
        assertTrue(feet.equals(inches));
        Quantity<LengthUnit> sum = feet.add(inches, LengthUnit.FEET);
        assertEquals(2.0, sum.getValue(), EPSILON);
    }

    @Test
    void testIMeasurableInterface_Evolution_WeightBackwardCompatible() {
        Quantity<WeightUnit> kg   = new Quantity<>(1.0,    WeightUnit.KILOGRAM);
        Quantity<WeightUnit> gram = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertTrue(kg.equals(gram));
    }

    @Test
    void testIMeasurableInterface_Evolution_VolumeBackwardCompatible() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0,    VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml    = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        assertTrue(litre.equals(ml));
    }

    @Test
    void testTemperatureDefaultMethodInheritance_NonTemperatureUnitsHaveDefaultTrue() {

        assertTrue(LengthUnit.YARD.supportsArithmetic());
        assertTrue(WeightUnit.GRAM.supportsArithmetic());
        assertTrue(VolumeUnit.GALLON.supportsArithmetic());
    }

    @Test
    void testTemperatureIntegrationWithGenericQuantity_ConvertTo() {
        Quantity<TemperatureUnit> celsius    = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> fahrenheit = celsius.convertTo(FAHRENHEIT);
        assertEquals(212.0, fahrenheit.getValue(), EPSILON);
        assertEquals(FAHRENHEIT, fahrenheit.getUnit());
    }

    @Test
    void testTemperatureIntegrationWithGenericQuantity_Equality() {
        Quantity<TemperatureUnit> a = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> b = new Quantity<>(212.0, FAHRENHEIT);
        assertEquals(a, b);
    }

    @Test
    void testTemperatureConversionPrecision_EpsilonTolerance() {

        Quantity<TemperatureUnit> result =
                new Quantity<>(50.0, CELSIUS).convertTo(FAHRENHEIT);
        assertEquals(122.0, result.getValue(), EPSILON);
    }

    @Test
    void testTemperatureConversionEdgeCase_VerySmallDifference() {

        Quantity<TemperatureUnit> a = new Quantity<>(20.0,    CELSIUS);
        Quantity<TemperatureUnit> b = new Quantity<>(20.00001, CELSIUS);
        assertTrue(a.equals(b));
    }

    @Test
    void testTemperatureUnit_NonLinearConversion_VerifiedByFormula() {

        double result = new Quantity<>(0.0, CELSIUS).convertTo(FAHRENHEIT).getValue();
        assertNotEquals(0.0, result, EPSILON);
        assertEquals(32.0, result, EPSILON);
    }
}