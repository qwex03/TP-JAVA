package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.springframework.stereotype.Repository;

// Fourni par le starter. Les noms (classes, attributs, méthodes, packages) ne sont pas imposés :
// renommez, déplacez, complétez ce dont vous avez besoin.
// Extrait de SWAPI : les identifiants sont ceux de SWAPI.
@Repository
public class MissionRepositoryInMemory implements MissionRepository {

    private static final List<Mission> MISSIONS = List.of(
            new Mission(1, "Sauvetage sur Tatooine", new Planete(1, "Tatooine"), new Vaisseau(10, "Millennium Falcon", 6)),
            new Mission(2, "Extraction sur Alderaan", new Planete(2, "Alderaan"), new Vaisseau(12, "X-wing", 0)),
            new Mission(3, "Reconnaissance de Yavin IV", new Planete(3, "Yavin IV"), new Vaisseau(12, "X-wing", 0)),
            new Mission(4, "Évacuation de Hoth", new Planete(4, "Hoth"), new Vaisseau(17, "Rebel transport", 90)),
            new Mission(5, "Infiltration de l'Étoile de la Mort", new Planete(1, "Tatooine"), new Vaisseau(9, "Death Star", 843342))
    );

    @Override
    public List<Mission> findAll() {
        return MISSIONS;
    }

    @Override
    public Optional<Mission> findById(int id) {
        return MISSIONS.stream().filter(m -> m.id() == id).findFirst();
    }
}
