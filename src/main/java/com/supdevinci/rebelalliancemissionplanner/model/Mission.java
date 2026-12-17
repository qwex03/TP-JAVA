package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.List;

// Les règles métier (R1, R2, R3) sont vérifiées par MissionService.
public record Mission(int id, String nom, Planete planeteCible, Vaisseau vaisseau, List<Personnage> equipage, StatutMission statut) {

    public Mission {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la mission " + id + " est obligatoire");
        }
        if (vaisseau == null) {
            throw new IllegalArgumentException("Le vaisseau de la mission " + id + " est obligatoire");
        }
        equipage = equipage == null ? List.of() : List.copyOf(equipage);
        statut = statut == null ? StatutMission.PLANIFIEE : statut;
    }
}
