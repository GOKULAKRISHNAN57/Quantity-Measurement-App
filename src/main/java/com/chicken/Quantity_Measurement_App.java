package com.chicken;

import static com.chicken.TemperatureUnit.*;

public class Quantity_Measurement_App {

    // Generic convert — works for any IMeasurable unit type
    public static <U extends IMeasurable> double convert(
            double value, U source, U target) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }
        if (source == null || target == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        return target.convertFromBaseUnit(source.convertToBaseUnit(value));
    }

    // Generic checkEquality — works for any IMeasurable unit type
    public static <U extends IMeasurable> boolean checkEquality(
            double value1, U unit1,
            double value2, U unit2) {

        return new Quantity<>(value1, unit1)
                .equals(new Quantity<>(value2, unit2));
    }

    public static void main(String[] args) {

        System.out.println("========== LENGTH ==========");

        Quantity<LengthUnit> oneFoot     = new Quantity<>(1.0,  LengthUnit.FEET);
        Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);

        System.out.println("1 Foot == 12 Inches : "
                + oneFoot.equals(twelveInches));
        System.out.println("1 Foot to Inches : "
                + oneFoot.convertTo(LengthUnit.INCHES));
        System.out.println("1 Foot + 12 Inches (Feet) : "
                + oneFoot.add(twelveInches, LengthUnit.FEET));

        System.out.println("\n========== WEIGHT ==========");

        Quantity<WeightUnit> oneKg       = new Quantity<>(1.0,    WeightUnit.KILOGRAM);
        Quantity<WeightUnit> thousandGram = new Quantity<>(1000.0, WeightUnit.GRAM);

        System.out.println("1 Kg == 1000 Gram : "
                + oneKg.equals(thousandGram));
        System.out.println("1 Kg + 1000 Gram (Kg) : "
                + oneKg.add(thousandGram, WeightUnit.KILOGRAM));


        System.out.println("\n========== VOLUME ==========");

        Quantity<VolumeUnit> litre      = new Quantity<>(1.0,    VolumeUnit.LITRE);
        Quantity<VolumeUnit> millilitre = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> gallon     = new Quantity<>(1.0,    VolumeUnit.GALLON);

        System.out.println("1 Litre == 1000 Millilitres : " + litre.equals(millilitre));
        System.out.println("1 Gallon to Litres : "          + gallon.convertTo(VolumeUnit.LITRE));
        System.out.println("1 Litre + 1000 Millilitres (Litre) : "
                + litre.add(millilitre, VolumeUnit.LITRE));
        System.out.println("1 Litre + 1000 Millilitres (Millilitre) : "
                + litre.add(millilitre, VolumeUnit.MILLILITRE));
        System.out.println("Volume vs Length : "
                + litre.equals(new Quantity<>(1.0, LengthUnit.FEET)));
        System.out.println("Volume vs Weight : "
                + litre.equals(new Quantity<>(1.0, WeightUnit.KILOGRAM)));

        System.out.println("\n========== TEMPERATURE EQUALITY COMPARISONS ==========");

        System.out.println("0°C == 32°F  : "
                + new Quantity<>(0.0,   CELSIUS).equals(new Quantity<>(32.0,   FAHRENHEIT)));
        System.out.println("273.15 K == 0°C : "
                + new Quantity<>(273.15, KELVIN).equals(new Quantity<>(0.0,    CELSIUS)));
        System.out.println("212°F == 100°C : "
                + new Quantity<>(212.0, FAHRENHEIT).equals(new Quantity<>(100.0, CELSIUS)));
        System.out.println("100°C == 373.15 K : "
                + new Quantity<>(100.0, CELSIUS).equals(new Quantity<>(373.15,  KELVIN)));
        System.out.println("50°C == 122°F : "
                + new Quantity<>(50.0,  CELSIUS).equals(new Quantity<>(122.0,  FAHRENHEIT)));

        System.out.println("\n========== TEMPERATURE CONVERSIONS ==========");

        System.out.println("100°C to °F : "
                + new Quantity<>(100.0,   CELSIUS).convertTo(FAHRENHEIT));
        System.out.println("32°F to °C  : "
                + new Quantity<>(32.0,    FAHRENHEIT).convertTo(CELSIUS));
        System.out.println("273.15 K to °C : "
                + new Quantity<>(273.15,  KELVIN).convertTo(CELSIUS));
        System.out.println("0°C to K    : "
                + new Quantity<>(0.0,     CELSIUS).convertTo(KELVIN));
        System.out.println("-40°C to °F : "
                + new Quantity<>(-40.0,   CELSIUS).convertTo(FAHRENHEIT));

        System.out.println("\n========== UNSUPPORTED OPERATIONS (Error Handling) ==========");

        tryUnsupported("ADD",      () ->
                new Quantity<>(100.0, CELSIUS).add(new Quantity<>(50.0, CELSIUS)));
        tryUnsupported("SUBTRACT", () ->
                new Quantity<>(100.0, CELSIUS).subtract(new Quantity<>(50.0, CELSIUS)));
        tryUnsupported("DIVIDE",   () ->
                new Quantity<>(100.0, CELSIUS).divide(new Quantity<>(50.0, CELSIUS)));

        System.out.println("\n========== CROSS-CATEGORY PREVENTION ==========");

        System.out.println("100°C == 100 FEET    : "
                + new Quantity<>(100.0, CELSIUS).equals(new Quantity<>(100.0, LengthUnit.FEET)));
        System.out.println("50°C  == 50 KILOGRAM : "
                + new Quantity<>(50.0,  CELSIUS).equals(new Quantity<>(50.0,  WeightUnit.KILOGRAM)));
    }


    private static void tryUnsupported(String label, Runnable action) {
        try {
            action.run();
            System.out.println(label + " → (no exception thrown — unexpected!)");
        } catch (UnsupportedOperationException e) {
            System.out.println(label + " → UnsupportedOperationException: " + e.getMessage());
        }
    }
}