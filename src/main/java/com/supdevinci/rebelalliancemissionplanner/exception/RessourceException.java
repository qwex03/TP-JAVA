package com.supdevinci.rebelalliancemissionplanner.exception;

public class RessourceException extends MissionPlannerException {

    public RessourceException(int maxMissionsEnCours) {
        super("Il y a trop de missions en cours : " + maxMissionsEnCours + " missions planifiées au plus en même temps");
    }
}
