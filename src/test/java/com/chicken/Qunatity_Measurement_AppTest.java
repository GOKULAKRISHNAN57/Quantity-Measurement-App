package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_FeetToFeet_SameValue() {

        assertTrue(
                Qunatity_Measurement_App.checkEquality(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET,
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET
                )
        );
    }

    @Test
    void testEquality_InchToInch_SameValue() {

        assertTrue(
                Qunatity_Measurement_App.checkEquality(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.INCH,
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.INCH
                )
        );
    }

    @Test
    void testEquality_FeetToInch_EquivalentValue() {

        assertTrue(
                Qunatity_Measurement_App.checkEquality(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET,
                        12.0,
                        Qunatity_Measurement_App.LengthUnit.INCH
                )
        );
    }

    @Test
    void testEquality_InchToFeet_EquivalentValue() {

        assertTrue(
                Qunatity_Measurement_App.checkEquality(
                        12.0,
                        Qunatity_Measurement_App.LengthUnit.INCH,
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET
                )
        );
    }

    @Test
    void testEquality_FeetToFeet_DifferentValue() {

        assertFalse(
                Qunatity_Measurement_App.checkEquality(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET,
                        2.0,
                        Qunatity_Measurement_App.LengthUnit.FEET
                )
        );
    }

    @Test
    void testEquality_InchToInch_DifferentValue() {

        assertFalse(
                Qunatity_Measurement_App.checkEquality(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.INCH,
                        2.0,
                        Qunatity_Measurement_App.LengthUnit.INCH
                )
        );
    }

    @Test
    void testEquality_SameReference() {

        Qunatity_Measurement_App.QuantityLength q =
                new Qunatity_Measurement_App.QuantityLength(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET
                );

        assertTrue(q.equals(q));
    }

    @Test
    void testEquality_NullComparison() {

        Qunatity_Measurement_App.QuantityLength q =
                new Qunatity_Measurement_App.QuantityLength(
                        1.0,
                        Qunatity_Measurement_App.LengthUnit.FEET
                );

        assertFalse(q.equals(null));
    }

    @Test
    void testEquality_NullUnit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Qunatity_Measurement_App.QuantityLength(
                        1.0,
                        null
                )
        );
    }
}
