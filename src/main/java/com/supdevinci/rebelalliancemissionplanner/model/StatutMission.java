package com.supdevinci.rebelalliancemissionplanner.model;

public enum StatutMission {
    PLANIFIEE("Planifiée"),
    EN_COURS("En cours"),
    TERMINEE("Terminée"),
    ANNULEE("Annulée"),
    ECHOUEE("Échouée");

    private final String libelle;

    StatutMission(String libelle) {
        this.libelle = libelle;
    }

    public String libelle() {
        return libelle;
    }

    public boolean estActive() {
        return this == PLANIFIEE || this == EN_COURS;
    }
}
