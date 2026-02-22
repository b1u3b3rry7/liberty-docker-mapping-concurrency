package dev.java.advanced.jpa.transformer;

import java.util.List;

public abstract class Transformer<E, D> {

    abstract E transformDTO(D dto);

    abstract D transformEntity(E entity);

    protected boolean isInitialized(List<?> list) {
        try {
            return list.size() >= 0;
        } catch (Exception e) {
            return false;
        }
    }
}
