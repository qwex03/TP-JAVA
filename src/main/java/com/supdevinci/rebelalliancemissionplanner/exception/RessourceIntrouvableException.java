package com.supdevinci.rebelalliancemissionplanner.exception;

public class RessourceIntrouvableException extends MissionPlannerException {

    public RessourceIntrouvableException(String type, int id) {
        super("Aucun(e) " + type + " d'id " + id + " dans le catalogue");
    }
}
