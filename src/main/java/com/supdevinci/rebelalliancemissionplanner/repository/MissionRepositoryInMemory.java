package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.stereotype.Repository;

@Repository
public class MissionRepositoryInMemory implements MissionRepository {

    private final List<Mission> missions = new ArrayList<>(List.of(
            new Mission(1, "Sauvetage de la princesse",
                    new Planete(2, "Alderaan"),
                    new Vaisseau(10, "Millennium Falcon", 6),
                    List.of(new Personnage(14, "Han Solo"),
                            new Personnage(13, "Chewbacca"),
                            new Personnage(1, "Luke Skywalker"))),
            new Mission(2, "Reconnaissance solo",
                    new Planete(1, "Tatooine"),
                    new Vaisseau(12, "X-wing", 0),
                    List.of(new Personnage(18, "Wedge Antilles"))),
            new Mission(3, "Évacuation de la base Echo",
                    new Planete(4, "Hoth"),
                    new Vaisseau(17, "Rebel transport", 90),
                    List.of(new Personnage(5, "Leia Organa"),
                            new Personnage(9, "Biggs Darklighter"),
                            new Personnage(19, "Jek Tono Porkins"))),
            new Mission(4, "Infiltration de la station",
                    new Planete(3, "Yavin IV"),
                    new Vaisseau(9, "Death Star", 843342),
                    List.of(new Personnage(25, "Lando Calrissian"),
                            new Personnage(31, "Nien Nunb")))));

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
}
