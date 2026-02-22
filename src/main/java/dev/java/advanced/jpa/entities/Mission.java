package dev.java.advanced.jpa.entities;

import dev.java.advanced.jpa.entities.keys.MissionId;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Mission {

    @EmbeddedId
    private MissionId id;

    @Column(updatable = false, nullable = false)
    private String objective;

    @Column(updatable = false, nullable = false)
    private LocalDate startDate;

    public MissionId getId() {
        return id;
    }

    public void setId(MissionId id) {
        this.id = id;
    }

    public String getObjective() {
        return objective;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
}
