package dev.java.advanced.jpa.data;

import dev.java.advanced.jpa.entities.Mission;
import dev.java.advanced.jpa.entities.keys.MissionId;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.Startup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class DataInitializer {

    private static final Logger LOGGER = Logger.getLogger(DataInitializer.class.getName());

    @PersistenceContext(name = "jpa-unit")
    private EntityManager em;

    @Transactional
    public void init(@Observes Startup event) {
        if (em == null) {
            throw new IllegalStateException("EntityManager konnte nicht injiziert werden!");
        }

        Long count = em.createQuery("SELECT COUNT(m) FROM Mission m", Long.class).getSingleResult();

        if (count == 0) {
            createMissions();
        }

        System.out.println("Database initialized with CDI StartupEvent");
    }

    private void createMissions() {
        List<String> sectors = List.of("Alpha", "Bravo", "Charlie", "Echo", "Foxtrott", "Lambda", "Test");

        for (int i = 0; i < 7; i++) {
            MissionId id = new MissionId(sectors.get(i), i);

            Mission mission = new Mission();
            mission.setId(id);
            mission.setObjective("Objective " + i);
            mission.setStartDate(LocalDate.now());

            em.persist(mission);
        }
        LOGGER.info("Missionen wurden gespeichert");
    }

//
//    private Double getRandomInt() {
//        Random rand = new Random();
//        return rand.nextDouble(5);
//    }
}
