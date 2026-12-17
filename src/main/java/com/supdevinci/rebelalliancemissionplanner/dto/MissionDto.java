package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.ArrayList;
import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public record MissionDto(int id, String nom, PlaneteDto planeteCible, VaisseauDto vaisseau, List<PersonnageDto> equipage, String statut) {

    public static MissionDto from(Mission mission) {
        List<PersonnageDto> equipage = new ArrayList<>();
        for (Personnage personnage : mission.equipage()) {
            equipage.add(PersonnageDto.from(personnage));
        }
        return new MissionDto(
                mission.id(),
                mission.nom(),
                PlaneteDto.from(mission.planeteCible()),
                VaisseauDto.from(mission.vaisseau()),
                equipage,
                mission.terminee() ? "Terminée" : "Planifiée");
    }

    public record Liste(List<MissionDto> missions) {
    }

    public record Creer(String nom, int planeteId, int vaisseauId, List<Integer> equipageIds) {

        public Creer {
            equipageIds = equipageIds == null ? List.of() : equipageIds;
        }
    }
}
