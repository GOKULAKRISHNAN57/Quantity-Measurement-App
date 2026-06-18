package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testAddition_ExplicitTargetUnit_Feet() {

        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                feet.add(inches, LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Inches() {

        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                feet.add(inches, LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Yards() {

        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                feet.add(inches, LengthUnit.YARD);

        assertEquals(0.6667, result.getValue(), 0.001);
        assertEquals(LengthUnit.YARD, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Centimeters() {

        Quantity<LengthUnit> inch1 =
                new Quantity<>(1.0, LengthUnit.INCHES);

        Quantity<LengthUnit> inch2 =
                new Quantity<>(1.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                inch1.add(inch2, LengthUnit.CENTIMETER);

        assertEquals(5.08, result.getValue(), 0.01);
        assertEquals(LengthUnit.CENTIMETER, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {

        Quantity<LengthUnit> yards =
                new Quantity<>(2.0, LengthUnit.YARD);

        Quantity<LengthUnit> feet =
                new Quantity<>(3.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                yards.add(feet, LengthUnit.YARD);

        assertEquals(3.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {

        Quantity<LengthUnit> yards =
                new Quantity<>(2.0, LengthUnit.YARD);

        Quantity<LengthUnit> feet =
                new Quantity<>(3.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                yards.add(feet, LengthUnit.FEET);

        assertEquals(9.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Commutativity() {

        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result1 =
                feet.add(inches, LengthUnit.YARD);

        Quantity<LengthUnit> result2 =
                inches.add(feet, LengthUnit.YARD);

        assertEquals(result1.getValue(), result2.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_WithZero() {

        Quantity<LengthUnit> feet =
                new Quantity<>(5.0, LengthUnit.FEET);

        Quantity<LengthUnit> zero =
                new Quantity<>(0.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                feet.add(zero, LengthUnit.YARD);

        assertEquals(1.6667, result.getValue(), 0.001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NegativeValues() {

        Quantity<LengthUnit> first =
                new Quantity<>(5.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(-2.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                first.add(second, LengthUnit.INCHES);

        assertEquals(36.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NullTargetUnit() {

        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertThrows(
                IllegalArgumentException.class,
                () -> feet.add(inches, null)
        );
    }

    @Test
    void testAddition_ExplicitTargetUnit_LargeToSmallScale() {

        Quantity<LengthUnit> first =
                new Quantity<>(1000.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(500.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                first.add(second, LengthUnit.INCHES);

        assertEquals(18000.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SmallToLargeScale() {

        Quantity<LengthUnit> first =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                first.add(second, LengthUnit.YARD);

        assertEquals(0.6667, result.getValue(), 0.001);
    }

    @Test
    void testConversion_FeetToInches() {

        assertEquals(
                12.0,
                Quantity_Measurement_App.convert(
                        1.0, LengthUnit.FEET, LengthUnit.INCHES),
                0.0001);
    }

    @Test
    void testConversion_InchesToFeet() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        24.0, LengthUnit.INCHES, LengthUnit.FEET),
                0.0001);
    }

    @Test
    void testConversion_YardsToInches() {

        assertEquals(
                36.0,
                Quantity_Measurement_App.convert(
                        1.0, LengthUnit.YARD, LengthUnit.INCHES),
                0.0001);
    }

    @Test
    void testConversion_InchesToYards() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        72.0, LengthUnit.INCHES, LengthUnit.YARD),
                0.0001);
    }

    @Test
    void testConversion_CentimetersToInches() {

        assertEquals(
                1.0,
                Quantity_Measurement_App.convert(
                        2.54, LengthUnit.CENTIMETER, LengthUnit.INCHES),
                0.0001);
    }

    @Test
    void testConversion_FeetToYard() {

        assertEquals(
                2.0,
                Quantity_Measurement_App.convert(
                        6.0, LengthUnit.FEET, LengthUnit.YARD),
                0.0001);
    }

    @Test
    void testConversion_ZeroValue() {

        assertEquals(
                0.0,
                Quantity_Measurement_App.convert(
                        0.0, LengthUnit.FEET, LengthUnit.INCHES),
                0.0001);
    }

    @Test
    void testConversion_NegativeValue() {

        assertEquals(
                -12.0,
                Quantity_Measurement_App.convert(
                        -1.0, LengthUnit.FEET, LengthUnit.INCHES),
                0.0001);
    }

    @Test
    void testConversion_RoundTrip_PreservesValue() {

        double original = 5.0;

        double inches = Quantity_Measurement_App.convert(
                original, LengthUnit.FEET, LengthUnit.INCHES);

        double feet = Quantity_Measurement_App.convert(
                inches, LengthUnit.INCHES, LengthUnit.FEET);

        assertEquals(original, feet, 0.0001);
    }

    @Test
    void testConversion_InvalidUnit_Throws() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        1.0, null, LengthUnit.FEET)
        );
    }

    @Test
    void testConversion_NaNOrInfinite_Throws() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        Double.NaN, LengthUnit.FEET, LengthUnit.INCHES)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> Quantity_Measurement_App.convert(
                        Double.POSITIVE_INFINITY, LengthUnit.FEET, LengthUnit.INCHES)
        );
    }

    @Test
    void testEquality_YardToYard_SameValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.YARD,
                        1.0, LengthUnit.YARD)
        );
    }

    @Test
    void testEquality_YardToYard_DifferentValue() {

        assertFalse(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.YARD,
                        2.0, LengthUnit.YARD)
        );
    }

    @Test
    void testEquality_YardToFeet_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.YARD,
                        3.0, LengthUnit.FEET)
        );
    }

    @Test
    void testEquality_FeetToYard_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        3.0, LengthUnit.FEET,
                        1.0, LengthUnit.YARD)
        );
    }

    @Test
    void testEquality_YardToInches_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.YARD,
                        36.0, LengthUnit.INCHES)
        );
    }

    @Test
    void testEquality_InchesToYard_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        36.0, LengthUnit.INCHES,
                        1.0, LengthUnit.YARD)
        );
    }

    @Test
    void testEquality_CentimeterToCentimeter_SameValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        2.0, LengthUnit.CENTIMETER,
                        2.0, LengthUnit.CENTIMETER)
        );
    }

    @Test
    void testEquality_CentimeterToInch_EquivalentValue() {

        assertTrue(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.CENTIMETER,
                        0.393701, LengthUnit.INCHES)
        );
    }

    @Test
    void testEquality_CentimeterToFeet_NonEquivalentValue() {

        assertFalse(
                Quantity_Measurement_App.checkEquality(
                        1.0, LengthUnit.CENTIMETER,
                        1.0, LengthUnit.FEET)
        );
    }

    @Test
    void testEquality_NullUnit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Quantity<>(1.0, null)
        );
    }

    @Test
    void testEquality_SameReference() {

        Quantity<LengthUnit> quantity =
                new Quantity<>(1.0, LengthUnit.YARD);

        assertTrue(quantity.equals(quantity));
    }

    @Test
    void testEquality_NullComparison() {

        Quantity<LengthUnit> quantity =
                new Quantity<>(1.0, LengthUnit.CENTIMETER);

        assertFalse(quantity.equals(null));
    }

    @Test
    void testEquality_LitreToLitre() {
        Quantity<VolumeUnit> q1 =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> q2 =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        assertEquals(q1, q2);
    }

    @Test
    void testEquality_LitreToMillilitre() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> ml =
                new Quantity<>(1000.0,
                        VolumeUnit.MILLILITRE);

        assertEquals(litre, ml);
    }

    @Test
    void testEquality_GallonToLitre() {

        Quantity<VolumeUnit> gallon =
                new Quantity<>(1.0,
                        VolumeUnit.GALLON);

        Quantity<VolumeUnit> litre =
                new Quantity<>(3.78541,
                        VolumeUnit.LITRE);

        assertEquals(gallon, litre);
    }

    @Test
    void testConversion_LitreToMillilitre() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> result =
                litre.convertTo(
                        VolumeUnit.MILLILITRE);

        assertEquals(
                new Quantity<>(1000.0,
                        VolumeUnit.MILLILITRE),
                result);
    }

    @Test
    void testConversion_GallonToLitre() {

        Quantity<VolumeUnit> gallon =
                new Quantity<>(1.0,
                        VolumeUnit.GALLON);

        Quantity<VolumeUnit> result =
                gallon.convertTo(
                        VolumeUnit.LITRE);

        assertEquals(
                new Quantity<>(3.78541,
                        VolumeUnit.LITRE),
                result);
    }

    @Test
    void testAddition_LitrePlusMillilitre() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> ml =
                new Quantity<>(1000.0,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                litre.add(
                        ml,
                        VolumeUnit.LITRE);

        assertEquals(
                new Quantity<>(2.0,
                        VolumeUnit.LITRE),
                result);
    }

    @Test
    void testAddition_GallonPlusLitre() {

        Quantity<VolumeUnit> gallon =
                new Quantity<>(1.0,
                        VolumeUnit.GALLON);

        Quantity<VolumeUnit> litre =
                new Quantity<>(3.78541,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> result =
                gallon.add(
                        litre,
                        VolumeUnit.GALLON);

        assertEquals(
                new Quantity<>(2.0,
                        VolumeUnit.GALLON),
                result);
    }

    @Test
    void testVolumeVsLength() {

        Quantity<VolumeUnit> volume =
                new Quantity<>(1.0,
                        VolumeUnit.LITRE);

        Quantity<LengthUnit> length =
                new Quantity<>(1.0,
                        LengthUnit.FEET);

        assertNotEquals(volume, length);
    }

    @Test
    void testVolumeVsWeight() {

        Quantity<VolumeUnit> volume =
                new Quantity<>(1.0,
                        VolumeUnit.LITRE);

        Quantity<WeightUnit> weight =
                new Quantity<>(1.0,
                        WeightUnit.KILOGRAM);

        assertNotEquals(volume, weight);
    }
}