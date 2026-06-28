package com.chicken;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


public class QuantityMeasurementRepository {

    private final List<QuantityMeasurementEntity> store  = new ArrayList<>();
    private final AtomicLong                      idSeq  = new AtomicLong(1);

    public QuantityMeasurementEntity save(
            double value1, String unit1,
            double value2, String unit2,
            String operation,
            String result) {

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                idSeq.getAndIncrement(),
                value1, unit1,
                value2, unit2,
                operation,
                result
        );

        store.add(entity);
        return entity;
    }


    public List<QuantityMeasurementEntity> findAll() {
        return Collections.unmodifiableList(store);
    }


    public List<QuantityMeasurementEntity> findByOperation(String operation) {
        List<QuantityMeasurementEntity> result = new ArrayList<>();
        for (QuantityMeasurementEntity e : store) {
            if (e.getOperation().equalsIgnoreCase(operation)) {
                result.add(e);
            }
        }
        return Collections.unmodifiableList(result);
    }


    public QuantityMeasurementEntity findById(long id) {
        for (QuantityMeasurementEntity e : store) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public int count() {
        return store.size();
    }

    public void clear() {
        store.clear();
        idSeq.set(1);
    }
}