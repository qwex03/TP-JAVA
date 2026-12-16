package com.supdevinci.rebelalliancemissionplanner.exception;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public class EquipageTropNombreuxException extends MissionPlannerException {

    public EquipageTropNombreuxException(Vaisseau vaisseau, int tailleEquipage) {
        super("L'équipage (" + tailleEquipage + ") dépasse la capacité du vaisseau " + vaisseau.nom()
                + " : " + (vaisseau.capacitePassagers() + 1) + " personnes au plus (pilote + "
                + vaisseau.capacitePassagers() + " passagers)");
    }
}
