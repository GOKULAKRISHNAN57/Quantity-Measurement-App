package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Qunatity_Measurement_AppTest {


    @Test
    public void testFeetEquality_SameValue() {

        assertTrue(
                Qunatity_Measurement_App.checkFeetEquality(1.0, 1.0));
    }

    @Test
    public void testFeetEquality_DifferentValue() {

        assertFalse(
                Qunatity_Measurement_App.checkFeetEquality(1.0, 2.0));
    }

    @Test
    public void testInchesEquality_SameValue() {

        assertTrue(
                Qunatity_Measurement_App.checkInchesEquality(1.0, 1.0));
    }

    @Test
    public void testInchesEquality_DifferentValue() {

        assertFalse(
                Qunatity_Measurement_App.checkInchesEquality(1.0, 2.0));
    }

    @Test
    public void testEquality_NullComparison() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        assertFalse(f1.equals(null));
    }

    @Test
    public void testEquality_NonNumericInput() {

        Qunatity_Measurement_App.Inches i1 = new Qunatity_Measurement_App.Inches(1.0);

        assertFalse(i1.equals("abc"));
    }

    @Test
    public void testEquality_SameReference() {

        Qunatity_Measurement_App.Feet f1 = new Qunatity_Measurement_App.Feet(1.0);

        assertTrue(f1.equals(f1));
    }
}
