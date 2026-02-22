package dev.java.advanced.jpa.repository;

import dev.java.advanced.jpa.entities.SpaceVehicle;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class SpaceVehicleRepository extends AbstractCrudRepository<Long, SpaceVehicle> {

    public SpaceVehicleRepository() {
        super(SpaceVehicle.class);
    }

}
