package com.supdevinci.rebelalliancemissionplanner.service;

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

import org.springframework.stereotype.Service;

@Service
public class MissionService {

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
        Planete planete = planetes.findById(planeteId).orElseThrow(() -> new RessourceIntrouvableException("planète", planeteId));
        Vaisseau vaisseau = vaisseaux.findById(vaisseauId).orElseThrow(() -> new RessourceIntrouvableException("vaisseau", vaisseauId));
        List<Personnage> equipage = equipageIds.stream()
                .map(id -> personnages.findById(id)
                        .orElseThrow(() -> new RessourceIntrouvableException("personnage", id)))
                .toList();
        if (equipage.size() > vaisseau.capacitePassagers() + 1) {
            throw new EquipageTropNombreuxException(vaisseau, equipage.size());
        }

        for (Mission mission : missions.findAll()) {
            if (mission.vaisseau().id() == vaisseauId) {
                throw new VaisseauDejaEngageException(vaisseau, mission);
            }
        }

        int id = missions.findAll().size() + 1;
        return missions.save(new Mission(id, nom, planete, vaisseau, equipage));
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
}
