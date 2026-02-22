package dev.java.advanced.jpa.transformer;

import dev.java.advanced.jpa.dto.FreighterDTO;
import dev.java.advanced.jpa.dto.SpaceVehicleDTO;
import dev.java.advanced.jpa.dto.StarFighterDTO;
import dev.java.advanced.jpa.entities.Freighter;
import dev.java.advanced.jpa.entities.SpaceVehicle;
import dev.java.advanced.jpa.entities.StarFighter;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SpaceVehicleTransformer {

    @SuppressWarnings("unchecked")
    public <T extends SpaceVehicle> T transformDTO(SpaceVehicleDTO dto) {
        return (T) switch (dto) {
            case StarFighterDTO sfDto -> {
                StarFighter sf = new StarFighter();
                sf.setName(sfDto.getName());
                sf.setStatus(sfDto.getStatus());
                sf.setLaserCount(sfDto.getLaserCount());
                yield sf;
            }
            case FreighterDTO frDto -> {
                Freighter fr = new Freighter();
                fr.setName(frDto.getName());
                fr.setStatus(frDto.getStatus());
                fr.setCargoCapacity(frDto.getCargoCapacity());
                yield fr;
            }
            case null, default -> null;
        };
    }

    @SuppressWarnings("unchecked")
    public <D extends SpaceVehicleDTO> D transformEntity(SpaceVehicle entity) {
        return (D) switch (entity) {
            case StarFighter sf -> {
                StarFighterDTO dto = new StarFighterDTO();
                dto.setId(sf.getId());
                dto.setName(sf.getName());
                dto.setStatus(sf.getStatus());
                dto.setLaserCount(sf.getLaserCount());
                yield dto;
            }
            case Freighter fr -> {
                FreighterDTO dto = new FreighterDTO();
                dto.setId(fr.getId());
                dto.setName(fr.getName());
                dto.setStatus(fr.getStatus());
                dto.setCargoCapacity(fr.getCargoCapacity());
                yield dto;
            }
            case null, default -> null;
        };
    }

}