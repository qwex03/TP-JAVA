package com.supdevinci.rebelalliancemissionplanner.model;

import java.util.List;

public record Mission(int id, String nom, Planete targPlanete, Vaisseau vaisseau, List<Personnage> equipage) {

    public Mission {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la mission " + id + " est obligatoire");
        }
        equipage = equipage == null ? List.of() : List.copyOf(equipage);
    }
}
