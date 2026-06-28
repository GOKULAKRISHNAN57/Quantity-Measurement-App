package com.chicken;

public class QuantityMeasurementApp_UC15 {

    public static void main(String[] args) {


        QuantityMeasurementRepository repository =
                new QuantityMeasurementRepository();

        QuantityMeasurementService service =
                new QuantityMeasurementServiceImpl(repository);

        QuantityMeasurementController controller =
                new QuantityMeasurementController(service);

        System.out.println("========== LENGTH ==========");

        controller.compare(
                new QuantityDTO(1.0,  "FEET"),
                new QuantityDTO(12.0, "INCHES")
        );

        controller.convert(
                new QuantityDTO(1.0, "FEET"), "INCHES"
        );

        controller.add(
                new QuantityDTO(1.0,  "FEET"),
                new QuantityDTO(12.0, "INCHES"),
                "FEET"
        );

        controller.subtract(
                new QuantityDTO(2.0,  "FEET"),
                new QuantityDTO(12.0, "INCHES"),
                "FEET"
        );

        controller.divide(
                new QuantityDTO(2.0, "FEET"),
                new QuantityDTO(1.0, "FEET")
        );

        System.out.println("\n========== WEIGHT ==========");

        controller.compare(
                new QuantityDTO(1.0,    "KILOGRAM"),
                new QuantityDTO(1000.0, "GRAM")
        );

        controller.convert(
                new QuantityDTO(1.0, "KILOGRAM"), "GRAM"
        );

        controller.add(
                new QuantityDTO(1.0,    "KILOGRAM"),
                new QuantityDTO(1000.0, "GRAM"),
                "KILOGRAM"
        );

        controller.divide(
                new QuantityDTO(10.0, "KILOGRAM"),
                new QuantityDTO(2.0,  "KILOGRAM")
        );


        System.out.println("\n========== VOLUME ==========");

        controller.compare(
                new QuantityDTO(1.0,    "LITRE"),
                new QuantityDTO(1000.0, "MILLILITRE")
        );

        controller.convert(
                new QuantityDTO(1.0, "GALLON"), "LITRE"
        );

        controller.add(
                new QuantityDTO(1.0,    "LITRE"),
                new QuantityDTO(1000.0, "MILLILITRE"),
                "LITRE"
        );


        System.out.println("\n========== TEMPERATURE EQUALITY ==========");

        controller.compare(
                new QuantityDTO(0.0,  "CELSIUS"),
                new QuantityDTO(32.0, "FAHRENHEIT")
        );

        controller.compare(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(212.0, "FAHRENHEIT")
        );

        controller.compare(
                new QuantityDTO(273.15, "KELVIN"),
                new QuantityDTO(0.0,    "CELSIUS")
        );

        controller.compare(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(373.15, "KELVIN")
        );


        System.out.println("\n========== TEMPERATURE CONVERSION ==========");

        controller.convert(new QuantityDTO(100.0,   "CELSIUS"),    "FAHRENHEIT");
        controller.convert(new QuantityDTO(32.0,    "FAHRENHEIT"), "CELSIUS");
        controller.convert(new QuantityDTO(273.15,  "KELVIN"),     "CELSIUS");
        controller.convert(new QuantityDTO(0.0,     "CELSIUS"),    "KELVIN");
        controller.convert(new QuantityDTO(-40.0,   "CELSIUS"),    "FAHRENHEIT");

        System.out.println("\n========== TEMPERATURE UNSUPPORTED OPERATIONS ==========");

        controller.add(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(50.0,  "CELSIUS"),
                "CELSIUS"
        );

        controller.subtract(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(50.0,  "CELSIUS"),
                "CELSIUS"
        );

        controller.divide(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(50.0,  "CELSIUS")
        );


        System.out.println("\n========== CROSS-CATEGORY PREVENTION ==========");

        controller.compare(
                new QuantityDTO(100.0, "CELSIUS"),
                new QuantityDTO(100.0, "FEET")
        );

        controller.compare(
                new QuantityDTO(1.0, "LITRE"),
                new QuantityDTO(1.0, "KILOGRAM")
        );

        controller.printAllRecords(repository);
    }
}