package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testAddition_ExplicitTargetUnit_Feet() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(inches, LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Inches() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(inches, LengthUnit.INCH);

        assertEquals(24.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCH, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Yards() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(inches, LengthUnit.YARD);

        assertEquals(0.6667, result.getValue(), 0.001);
        assertEquals(LengthUnit.YARD, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Centimeters() {

        Quantity_Measurement_App.QuantityLength inch1 =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength inch2 =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                inch1.add(inch2, LengthUnit.CENTIMETER);

        assertEquals(5.08, result.getValue(), 0.01);
        assertEquals(LengthUnit.CENTIMETER, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {

        Quantity_Measurement_App.QuantityLength yards =
                new Quantity_Measurement_App.QuantityLength(
                        2.0, LengthUnit.YARD);

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        3.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                yards.add(feet, LengthUnit.YARD);

        assertEquals(3.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {

        Quantity_Measurement_App.QuantityLength yards =
                new Quantity_Measurement_App.QuantityLength(
                        2.0, LengthUnit.YARD);

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        3.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                yards.add(feet, LengthUnit.FEET);

        assertEquals(9.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Commutativity() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result1 =
                feet.add(inches, LengthUnit.YARD);

        Quantity_Measurement_App.QuantityLength result2 =
                inches.add(feet, LengthUnit.YARD);

        assertEquals(
                result1.getValue(),
                result2.getValue(),
                0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_WithZero() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        5.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength zero =
                new Quantity_Measurement_App.QuantityLength(
                        0.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(zero, LengthUnit.YARD);

        assertEquals(1.6667, result.getValue(), 0.001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NegativeValues() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        5.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        -2.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second, LengthUnit.INCH);

        assertEquals(36.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NullTargetUnit() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        assertThrows(
                IllegalArgumentException.class,
                () -> feet.add(inches, null)
        );
    }

    @Test
    void testAddition_ExplicitTargetUnit_LargeToSmallScale() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        1000.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        500.0, LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second, LengthUnit.INCH);

        assertEquals(18000.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SmallToLargeScale() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        12.0, LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second, LengthUnit.YARD);

        assertEquals(0.6667, result.getValue(), 0.001);
    }

    @Test
    void testAddition_SameUnit_FeetPlusFeet() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        2.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second);

        assertEquals(3.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_SameUnit_InchPlusInch() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        6.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        6.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second);

        assertEquals(12.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCH, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(inches);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_InchPlusFeet() {

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                inches.add(feet);

        assertEquals(24.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCH, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_YardPlusFeet() {

        Quantity_Measurement_App.QuantityLength yard =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.YARD);

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        3.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                yard.add(feet);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.YARD, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_CentimeterPlusInch() {

        Quantity_Measurement_App.QuantityLength cm =
                new Quantity_Measurement_App.QuantityLength(
                        2.54,
                        LengthUnit.CENTIMETER);

        Quantity_Measurement_App.QuantityLength inch =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                cm.add(inch);

        assertEquals(5.08, result.getValue(), 0.01);
        assertEquals(LengthUnit.CENTIMETER, result.getUnit());
    }

    @Test
    void testAddition_Commutativity() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength inches =
                new Quantity_Measurement_App.QuantityLength(
                        12.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result1 =
                feet.add(inches);

        Quantity_Measurement_App.QuantityLength result2 =
                inches.add(feet);

        assertEquals(2.0, result1.getValue(), 0.0001);
        assertEquals(24.0, result2.getValue(), 0.0001);
    }

    @Test
    void testAddition_WithZero() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        5.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength zero =
                new Quantity_Measurement_App.QuantityLength(
                        0.0,
                        LengthUnit.INCH);

        Quantity_Measurement_App.QuantityLength result =
                feet.add(zero);

        assertEquals(5.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_NegativeValues() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        5.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        -2.0,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second);

        assertEquals(3.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_NullSecondOperand() {

        Quantity_Measurement_App.QuantityLength feet =
                new Quantity_Measurement_App.QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> feet.add(null)
        );
    }

    @Test
    void testAddition_LargeValues() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        1_000_000,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        1_000_000,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second);

        assertEquals(
                2_000_000,
                result.getValue(),
                0.0001);
    }

    @Test
    void testAddition_SmallValues() {

        Quantity_Measurement_App.QuantityLength first =
                new Quantity_Measurement_App.QuantityLength(
                        0.001,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength second =
                new Quantity_Measurement_App.QuantityLength(
                        0.002,
                        LengthUnit.FEET);

        Quantity_Measurement_App.QuantityLength result =
                first.add(second);

        assertEquals(
                0.003,
                result.getValue(),
                0.0001);
    }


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
