package com.supdevinci.rebelalliancemissionplanner.exception;


public class SwapiIndisponibleException extends MissionPlannerException {

    public SwapiIndisponibleException(String url, Throwable cause) {
        super("SWAPI est indisponible (" + url + ") : impossible de récupérer les vaisseaux", cause);
    }
}
