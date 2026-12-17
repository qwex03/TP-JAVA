package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

public record PlaneteDto(int id, String nom) {

    public static PlaneteDto from(Planete planete) {
        return new PlaneteDto(planete.id(), planete.nom());
    }

    public record Liste(List<PlaneteDto> planetes) {
    }
}
