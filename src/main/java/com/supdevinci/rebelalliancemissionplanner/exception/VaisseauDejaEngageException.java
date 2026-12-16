package com.supdevinci.rebelalliancemissionplanner.exception;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public class VaisseauDejaEngageException extends MissionPlannerException {

    public VaisseauDejaEngageException(Vaisseau vaisseau, Mission missionEnCours) {
        super("Le vaisseau " + vaisseau.nom() + " est déjà engagé sur la mission "
                + missionEnCours.id() + " (" + missionEnCours.nom() + ")");
    }
}
