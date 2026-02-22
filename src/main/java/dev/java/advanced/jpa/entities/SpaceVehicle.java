package dev.java.advanced.jpa.entities;

import dev.java.advanced.jpa.converter.EngineStatusConverter;
import dev.java.advanced.jpa.enums.EngineStatus;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "VEHICLE_TYPE")
public class SpaceVehicle extends AbstractAuditEntity {

    private String name;

    @Convert(converter = EngineStatusConverter.class)
    private EngineStatus status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EngineStatus getStatus() {
        return status;
    }

    public void setStatus(EngineStatus status) {
        this.status = status;
    }
}
