package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testConversion_FeetToInches() {

        assertEquals(
                12.0,
                Quantity_Measurement_App.convert(
                        1.0,
                        LengthUnit.FEET,
                        LengthUnit.INCH),
                0.0001);
    }

    @Test
    void testConversion_InchesToFeet() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        24.0,
                        LengthUnit.INCH,
                        LengthUnit.FEET),
                0.0001);
    }

    @Test
    void testConversion_YardsToInches() {

        assertEquals(
                36.0,
                Quantity_Measurement_App.convert(
                        1.0,
                        LengthUnit.YARD,
                        LengthUnit.INCH),
                0.0001);
    }

    @Test
    void testConversion_InchesToYards() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        72.0,
                        LengthUnit.INCH,
                        LengthUnit.YARD),
                0.0001);
    }

    @Test
    void testConversion_CentimetersToInches() {

        assertEquals(
                1.0,
                Quantity_Measurement_App.convert(
                        2.54,
                        LengthUnit.CENTIMETER,
                        LengthUnit.INCH),
                0.0001);
    }

    @Test
    void testConversion_FeetToYard() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        6.0,
                        LengthUnit.FEET,
                        LengthUnit.YARD),
                0.0001);
    }

    @Test
    void testConversion_ZeroValue() {

        assertEquals(
                0.0,
                Quantity_Measurement_App.convert(
                        0.0,
                        LengthUnit.FEET,
                        LengthUnit.INCH),
                0.0001);
    }

    @Test
    void testConversion_NegativeValue() {

        assertEquals(
                -12.0,
                Quantity_Measurement_App.convert(
                        -1.0,
                        LengthUnit.FEET,
                        LengthUnit.INCH),
                0.0001);
    }

    @Test
    void testConversion_RoundTrip_PreservesValue() {

        double original = 5.0;

        double inches =
                Quantity_Measurement_App.convert(
                        original,
                        LengthUnit.FEET,
                        LengthUnit.INCH);

        double feet =
                Quantity_Measurement_App.convert(
                        inches,
                        LengthUnit.INCH,
                        LengthUnit.FEET);

        assertEquals(
                original,
                feet,
                0.0001);
    }

    @Test
    void testConversion_InvalidUnit_Throws() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        1.0,
                        null,
                        LengthUnit.FEET)
        );
    }

    @Test
    void testConversion_NaNOrInfinite_Throws() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        Double.NaN,
                        LengthUnit.FEET,
                        LengthUnit.INCH)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        Double.POSITIVE_INFINITY,
                        LengthUnit.FEET,
                        LengthUnit.INCH)
        );
    }

    @Test
    void testEquality_YardToYard_SameValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.YARD,
                        1.0,
                        LengthUnit.YARD
                )
        );
    }

    @Test
    void testEquality_YardToYard_DifferentValue() {

        assertFalse(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.YARD,
                        2.0,
                        LengthUnit.YARD
                )
        );
    }

    @Test
    void testEquality_YardToFeet_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.YARD,
                        3.0,
                        LengthUnit.FEET
                )
        );
    }

    @Test
    void testEquality_FeetToYard_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        3.0,
                        LengthUnit.FEET,
                        1.0,
                        LengthUnit.YARD
                )
        );
    }

    @Test
    void testEquality_YardToInches_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.YARD,
                        36.0,
                        LengthUnit.INCH
                )
        );
    }

    @Test
    void testEquality_InchesToYard_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        36.0,
                        LengthUnit.INCH,
                        1.0,
                        LengthUnit.YARD
                )
        );
    }

    @Test
    void testEquality_CentimeterToCentimeter_SameValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        2.0,
                        LengthUnit.CENTIMETER,
                        2.0,
                        LengthUnit.CENTIMETER
                )
        );
    }

    @Test
    void testEquality_CentimeterToInch_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.CENTIMETER,
                        0.393701,
                        LengthUnit.INCH
                )
        );
    }

    @Test
    void testEquality_CentimeterToFeet_NonEquivalentValue() {

        assertFalse(
                Quantity_Measurement_App.checkEquality(
                        1.0,
                        LengthUnit.CENTIMETER,
                        1.0,
                        LengthUnit.FEET
                )
        );
    }

    @Test
    void testEquality_NullUnit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        null
                )
        );
    }

    @Test
    void testEquality_SameReference() {

        Quantity_Measurement_App.QuantityLength quantity =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.YARD
                );

        assertTrue(quantity.equals(quantity));
    }

    @Test
    void testEquality_NullComparison() {

        Quantity_Measurement_App.QuantityLength quantity =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.CENTIMETER
                );

        assertFalse(quantity.equals(null));
    }
}
