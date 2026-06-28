package com.chicken;


public class QuantityMeasurementServiceImpl implements QuantityMeasurementService {

    private final QuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(QuantityMeasurementRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }
        this.repository = repository;
    }

    @Override
    public boolean compare(QuantityDTO dto1, QuantityDTO dto2) {

        QuantityModel m1 = QuantityModel.fromDTO(dto1);
        QuantityModel m2 = QuantityModel.fromDTO(dto2);

        Quantity<IMeasurable> q1 = buildQuantity(m1);
        Quantity<IMeasurable> q2 = buildQuantity(m2);

        boolean result = q1.equals(q2);

        repository.save(
                dto1.getValue(), dto1.getUnitName(),
                dto2.getValue(), dto2.getUnitName(),
                "COMPARE",
                String.valueOf(result)
        );

        return result;
    }

    @Override
    public QuantityDTO convert(QuantityDTO source, String targetUnitName) {

        QuantityModel srcModel    = QuantityModel.fromDTO(source);
        QuantityModel targetModel = QuantityModel.fromDTO(
                new QuantityDTO(0.0, targetUnitName));

        validateSameCategory(srcModel, targetModel);

        Quantity<IMeasurable> q       = buildQuantity(srcModel);
        Quantity<IMeasurable> converted = q.convertTo(targetModel.getUnit());

        QuantityDTO resultDTO = new QuantityDTO(
                converted.getValue(),
                targetModel.getUnit().getUnitName()
        );

        repository.save(
                source.getValue(), source.getUnitName(),
                0.0, targetUnitName,
                "CONVERT",
                resultDTO.toString()
        );

        return resultDTO;
    }


    @Override
    public QuantityDTO add(QuantityDTO dto1, QuantityDTO dto2, String targetUnitName) {

        QuantityModel m1         = QuantityModel.fromDTO(dto1);
        QuantityModel m2         = QuantityModel.fromDTO(dto2);
        QuantityModel targetModel = QuantityModel.fromDTO(
                new QuantityDTO(0.0, targetUnitName));

        validateSameCategory(m1, m2);

        Quantity<IMeasurable> q1     = buildQuantity(m1);
        Quantity<IMeasurable> q2     = buildQuantity(m2);
        Quantity<IMeasurable> result = q1.add(q2, targetModel.getUnit());

        QuantityDTO resultDTO = new QuantityDTO(
                result.getValue(),
                targetModel.getUnit().getUnitName()
        );

        repository.save(
                dto1.getValue(), dto1.getUnitName(),
                dto2.getValue(), dto2.getUnitName(),
                "ADD",
                resultDTO.toString()
        );

        return resultDTO;
    }


    @Override
    public QuantityDTO subtract(QuantityDTO dto1, QuantityDTO dto2, String targetUnitName) {

        QuantityModel m1         = QuantityModel.fromDTO(dto1);
        QuantityModel m2         = QuantityModel.fromDTO(dto2);
        QuantityModel targetModel = QuantityModel.fromDTO(
                new QuantityDTO(0.0, targetUnitName));

        validateSameCategory(m1, m2);

        Quantity<IMeasurable> q1     = buildQuantity(m1);
        Quantity<IMeasurable> q2     = buildQuantity(m2);
        Quantity<IMeasurable> result = q1.subtract(q2, targetModel.getUnit());

        QuantityDTO resultDTO = new QuantityDTO(
                result.getValue(),
                targetModel.getUnit().getUnitName()
        );

        repository.save(
                dto1.getValue(), dto1.getUnitName(),
                dto2.getValue(), dto2.getUnitName(),
                "SUBTRACT",
                resultDTO.toString()
        );

        return resultDTO;
    }


    @Override
    public double divide(QuantityDTO dto1, QuantityDTO dto2) {

        QuantityModel m1 = QuantityModel.fromDTO(dto1);
        QuantityModel m2 = QuantityModel.fromDTO(dto2);

        validateSameCategory(m1, m2);

        Quantity<IMeasurable> q1 = buildQuantity(m1);
        Quantity<IMeasurable> q2 = buildQuantity(m2);

        double result = q1.divide(q2);

        repository.save(
                dto1.getValue(), dto1.getUnitName(),
                dto2.getValue(), dto2.getUnitName(),
                "DIVIDE",
                String.valueOf(result)
        );

        return result;
    }


    @SuppressWarnings("unchecked")
    private Quantity<IMeasurable> buildQuantity(QuantityModel model) {
        return new Quantity<>(model.getValue(), (IMeasurable) model.getUnit());
    }


    private void validateSameCategory(QuantityModel m1, QuantityModel m2) {

        IMeasurable u1 = m1.getUnit();
        IMeasurable u2 = m2.getUnit();

        Class<?> cat1 = (u1 instanceof Enum<?>)
                ? ((Enum<?>) u1).getDeclaringClass()
                : u1.getClass();

        Class<?> cat2 = (u2 instanceof Enum<?>)
                ? ((Enum<?>) u2).getDeclaringClass()
                : u2.getClass();

        if (cat1 != cat2) {
            throw new IllegalArgumentException(
                    "Cannot operate on different measurement categories: "
                    + cat1.getSimpleName() + " vs " + cat2.getSimpleName()
            );
        }
    }
}