package dev.java.advanced.jpa.dto;

import jakarta.validation.constraints.Positive;

public class FreighterDTO extends SpaceVehicleDTO {

    @Positive
    private double cargoCapacity;

    public double getCargoCapacity() {
        return cargoCapacity;
    }

    public void setCargoCapacity(double cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }
}
