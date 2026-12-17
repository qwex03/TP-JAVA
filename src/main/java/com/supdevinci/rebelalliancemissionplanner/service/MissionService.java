package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.ArrayList;
import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.RessourceIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

@Service
public class MissionService {

    private static final Logger log = LoggerFactory.getLogger(MissionService.class);

    private final MissionRepository missions;
    private final PlaneteRepository planetes;
    private final VaisseauRepository vaisseaux;
    private final PersonnageRepository personnages;

    public MissionService(MissionRepository missions, PlaneteRepository planetes, VaisseauRepository vaisseaux, PersonnageRepository personnages) {
        this.missions = missions;
        this.planetes = planetes;
        this.vaisseaux = vaisseaux;
        this.personnages = personnages;
    }

    public Mission creerMission(String nom, int planeteId, int vaisseauId, List<Integer> equipageIds) {
        log.info("Création de la mission '{}' (planète={}, vaisseau={})", nom, planeteId, vaisseauId);
        Planete planete = planetes.findById(planeteId).orElseThrow(() -> new RessourceIntrouvableException("planète", planeteId));
        Vaisseau vaisseau = vaisseaux.findById(vaisseauId).orElseThrow(() -> new RessourceIntrouvableException("vaisseau", vaisseauId));
        List<Personnage> equipage = new ArrayList<>();
        for (int personnageId : equipageIds) {
            equipage.add(personnages.findById(personnageId)
                    .orElseThrow(() -> new RessourceIntrouvableException("personnage", personnageId)));
        }
        if (equipage.size() > vaisseau.capacitePassagers() + 1) {
            log.warn("Équipage trop nombreux pour le vaisseau {} : {}", vaisseauId, equipage.size());
            throw new EquipageTropNombreuxException(vaisseau, equipage.size());
        }


        for (Mission mission : missions.findAll()) {
            if (mission.vaisseau().id() == vaisseauId) {
                throw new VaisseauDejaEngageException(vaisseau, mission);
            }
        }

        int id = missions.findAll().size() + 1;
        log.debug("Mission créée : {}", new Mission(id, nom, planete, vaisseau, equipage, false));
        return missions.save(new Mission(id, nom, planete, vaisseau, equipage, false));
    }

    public Mission trouverMission(int id) {
        return missions.findById(id).orElseThrow(() -> new RessourceIntrouvableException("mission", id));
    }

    public List<Mission> listerMissions() {
        return missions.findAll();
    }

    public void supprimerMission(int id) {
        missions.deleteById(id);
    }

    public Mission terminerMission(int id) {
        Mission mission = trouverMission(id);
        Mission missionTerminee = new Mission(mission.id(), mission.nom(), mission.planeteCible(), mission.vaisseau(), mission.equipage(), true);
        return missions.save(missionTerminee);
    }
}
