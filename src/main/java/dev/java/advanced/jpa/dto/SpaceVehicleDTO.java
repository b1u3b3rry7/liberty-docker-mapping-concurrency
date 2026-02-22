package dev.java.advanced.jpa.dto;

import dev.java.advanced.jpa.enums.EngineStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class SpaceVehicleDTO {

    private Long id;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Nur Alphanumerische Zeichen erlaubt")
    @Size(min = 3, max = 20)
    private String name;

    private EngineStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
