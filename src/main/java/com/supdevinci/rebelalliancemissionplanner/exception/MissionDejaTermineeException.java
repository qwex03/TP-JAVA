package com.supdevinci.rebelalliancemissionplanner.exception;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public class MissionDejaTermineeException extends MissionPlannerException {

    public MissionDejaTermineeException(Mission mission) {
        super("La mission " + mission.id() + " (" + mission.nom() + ") est déjà " + mission.statut().libelle().toLowerCase());
    }
}
