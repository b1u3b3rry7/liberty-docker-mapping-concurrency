package dev.java.advanced.jpa.entities.keys;

import jakarta.persistence.Embeddable;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MissionId implements Serializable {

    @Serial
    private static final long serialVersionUID = 4897870947451377640L;

    private String sectorCode;
    private int missionNumber;

    public MissionId() {}

    public MissionId(String sectorCode, int missionNumber) {
        this.sectorCode = sectorCode;
        this.missionNumber = missionNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MissionId missionId = (MissionId) o;
        return missionNumber == missionId.missionNumber &&
            Objects.equals(sectorCode, missionId.sectorCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sectorCode, missionNumber);
    }
}
