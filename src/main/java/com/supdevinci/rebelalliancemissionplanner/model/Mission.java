package com.supdevinci.rebelalliancemissionplanner.model;


public record Mission(int id, String nom, Planete targPlanete, Vaisseau vaisseau) {

    public Mission {
         if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la mission " + id + " est obligatoire");
        }
    }
}