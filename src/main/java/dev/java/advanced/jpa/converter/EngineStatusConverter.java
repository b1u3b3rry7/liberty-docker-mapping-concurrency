package dev.java.advanced.jpa.converter;

import dev.java.advanced.jpa.enums.EngineStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class EngineStatusConverter implements AttributeConverter<EngineStatus, String> {

    @Override
    public String convertToDatabaseColumn(EngineStatus status) {
        return status == null ? null : status.getCode();
    }

    @Override
    public EngineStatus convertToEntityAttribute(String status) {
        return status == null ? null : EngineStatus.fromCode(status);
    }
}
