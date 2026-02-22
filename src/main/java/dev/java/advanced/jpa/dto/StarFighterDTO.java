package dev.java.advanced.jpa.dto;

import jakarta.validation.constraints.Positive;

public class StarFighterDTO extends SpaceVehicleDTO{

    @Positive
    private int laserCount;

    public int getLaserCount() {
        return laserCount;
    }

    public void setLaserCount(int laserCount) {
        this.laserCount = laserCount;
    }
}
