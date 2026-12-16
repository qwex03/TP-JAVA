package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

import org.springframework.stereotype.Repository;

@Repository
public class MissionRepositoryInMemory implements MissionRepository {

    private final List<Mission> missions;

    public MissionRepositoryInMemory(PlaneteRepository planetes, VaisseauRepository vaisseaux, PersonnageRepository personnages) {
        this.missions = List.of(
            new Mission(1, "Sauvetage sur Tatooine",
                    trouver(planetes.findById(1), "planète", 1),
                    trouver(vaisseaux.findById(10), "vaisseau", 10),
                    equipage(personnages, List.of(14, 13, 1))),
            new Mission(2, "Extraction sur Alderaan",
                    trouver(planetes.findById(2), "planète", 2),
                    trouver(vaisseaux.findById(12), "vaisseau", 12),
                    equipage(personnages, List.of(18))),
            new Mission(3, "Reconnaissance de Yavin IV",
                    trouver(planetes.findById(3), "planète", 3),
                    trouver(vaisseaux.findById(12), "vaisseau", 12),
                    equipage(personnages, List.of(9))),
            new Mission(4, "Évacuation de Hoth",
                    trouver(planetes.findById(4), "planète", 4),
                    trouver(vaisseaux.findById(17), "vaisseau", 17),
                    equipage(personnages, List.of(5, 19))),
            new Mission(5, "Infiltration de l'Étoile de la Mort",
                    trouver(planetes.findById(1), "planète", 1),
                    trouver(vaisseaux.findById(9), "vaisseau", 9),
                    equipage(personnages, List.of(25, 31)))
        );
    }

    private static <T> T trouver(Optional<T> resultat, String type, int id) {
        return resultat.orElseThrow(() ->
                new IllegalArgumentException("Aucun(e) " + type + " d'id " + id + " dans le catalogue"));
    }

    private static List<Personnage> equipage(PersonnageRepository repo, List<Integer> ids) {
        return ids.stream()
                .map(id -> trouver(repo.findById(id), "personnage", id))
                .toList();
    }

    @Override
    public List<Mission> findAll() {
        return missions;
    }

    @Override
    public Optional<Mission> findById(int id) {
        return missions.stream().filter(m -> m.id() == id).findFirst();
    }
}
