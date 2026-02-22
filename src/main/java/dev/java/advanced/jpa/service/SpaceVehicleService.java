package dev.java.advanced.jpa.service;

import dev.java.advanced.jpa.dto.FreighterDTO;
import dev.java.advanced.jpa.dto.StarFighterDTO;
import dev.java.advanced.jpa.entities.Freighter;
import dev.java.advanced.jpa.entities.SpaceVehicle;
import dev.java.advanced.jpa.entities.StarFighter;
import dev.java.advanced.jpa.repository.SpaceVehicleRepository;
import dev.java.advanced.jpa.transformer.SpaceVehicleTransformer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import java.time.Duration;

@ApplicationScoped
public class SpaceVehicleService {

    private @Inject SpaceVehicleRepository spaceVehicleRepository;
    private @Inject SpaceVehicleTransformer spaceVehicleTransformer;

    public StarFighterDTO saveStarFighter(StarFighterDTO starFighterDTO) {
        StarFighter spaceVehicle = spaceVehicleTransformer.transformDTO(starFighterDTO);
        spaceVehicle = (StarFighter) spaceVehicleRepository.create(spaceVehicle);

        return spaceVehicleTransformer.transformEntity(spaceVehicle);
    }

    public FreighterDTO saveFreighter(@Valid FreighterDTO freighterDTO) {
        Freighter freighter = spaceVehicleTransformer.transformDTO(freighterDTO);
        freighter = (Freighter) spaceVehicleRepository.create(freighter);

        return spaceVehicleTransformer.transformEntity(freighter);
    }

    @Transactional
    public void updateVehicle(Long id, String newName) {
        SpaceVehicle vehicle = spaceVehicleRepository.findByIdForUpdate(id)
            .orElseThrow(() -> new RuntimeException("Spacevehicle with id " + id + " not found"));

        vehicle.setName(newName);

    }

    @Transactional
    public void optlockTest(Long id, String newName) {
        SpaceVehicle vehicle = spaceVehicleRepository.findByIdForUpdate(id)
            .orElseThrow(() -> new RuntimeException("Spacevehicle with id " + id + " not found"));

        try {
            Thread.sleep(Duration.ofSeconds(5));
        } catch (Exception e) {

        }

        vehicle.setName(newName);
    }
}
