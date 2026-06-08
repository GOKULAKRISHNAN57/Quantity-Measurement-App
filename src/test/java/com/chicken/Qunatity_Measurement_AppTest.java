package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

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
