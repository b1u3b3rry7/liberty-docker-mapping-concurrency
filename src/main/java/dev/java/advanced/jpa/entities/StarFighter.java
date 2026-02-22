package dev.java.advanced.jpa.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("FIGHTER")
public class StarFighter extends SpaceVehicle {

    private int laserCount;

    public int getLaserCount() {
        return laserCount;
    }

    public void setLaserCount(int laserCount) {
        this.laserCount = laserCount;
    }
}
