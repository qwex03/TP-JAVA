package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

@Repository
@ConditionalOnProperty(name = "stockage.type", havingValue = "memory", matchIfMissing = true)
public class MissionRepositoryInMemory implements MissionRepository {

    private final List<Mission> missions = new ArrayList<>(List.of(
            new Mission(1, "Sauvetage de la princesse",
                    new Planete(2, "Alderaan"),
                    new Vaisseau(10, "Millennium Falcon", 6),
                    List.of(new Personnage(14, "Han Solo"),
                            new Personnage(13, "Chewbacca"),
                            new Personnage(1, "Luke Skywalker")), StatutMission.PLANIFIEE),
            new Mission(2, "Reconnaissance solo",
                    new Planete(1, "Tatooine"),
                    new Vaisseau(12, "X-wing", 0),
                    List.of(new Personnage(18, "Wedge Antilles")), StatutMission.PLANIFIEE),
            new Mission(3, "Évacuation de la base Echo",
                    new Planete(4, "Hoth"),
                    new Vaisseau(17, "Rebel transport", 90),
                    List.of(new Personnage(5, "Leia Organa"),
                            new Personnage(9, "Biggs Darklighter"),
                            new Personnage(19, "Jek Tono Porkins")), StatutMission.PLANIFIEE)));

    @Override
    public List<Mission> findAll() {
        return List.copyOf(missions);
    }

    @Override
    public Optional<Mission> findById(int id) {
        return missions.stream().filter(m -> m.id() == id).findFirst();
    }

    @Override
    public Mission save(Mission mission) {
        missions.add(mission);
        return mission;
    }

    @Override
    public void deleteById(int id) {
        missions.removeIf(m -> m.id() == id);
    }

    @Override
    public Mission terminerMission(int id) {
        Optional<Mission> missionOptional = findById(id);
        if (missionOptional.isPresent()) {
            Mission mission = missionOptional.get();
            Mission missionTerminee = new Mission(mission.id(), mission.nom(), mission.planeteCible(), mission.vaisseau(), mission.equipage(), StatutMission.TERMINEE);
            missions.remove(mission);
            missions.add(missionTerminee);
            return missionTerminee;
        } else {
            throw new IllegalArgumentException("Mission avec l'ID " + id + " introuvable.");
        }   
    }
}
