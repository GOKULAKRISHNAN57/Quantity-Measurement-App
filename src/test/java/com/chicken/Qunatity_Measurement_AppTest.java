package com.chicken;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Qunatity_Measurement_AppTest {


    //Same Level Test
    @Test
    public void testEquality_SameValue() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        Qunatity_Measurement_App.Feet f2 =
                new Qunatity_Measurement_App.Feet(1.0);

        assertTrue(f1.equals(f2));
    }

    //Different Level Test

    @Test
    public void testEquality_DifferentValue() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        Qunatity_Measurement_App.Feet f2 =
                new Qunatity_Measurement_App.Feet(2.0);

        assertFalse(f1.equals(f2));
    }

    //Null Comparison
    @Test
    public void testEquality_NullComparison() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        assertFalse(f1.equals(null));
    }

    //Non Numeric Input
    @Test
    public void testEquality_NonNumericInput() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        assertFalse(f1.equals("abc"));
    }

    //Same Reference Test
    @Test
    public void testEquality_SameReference() {

        Qunatity_Measurement_App.Feet f1 =
                new Qunatity_Measurement_App.Feet(1.0);

        assertTrue(f1.equals(f1));
    }
}
