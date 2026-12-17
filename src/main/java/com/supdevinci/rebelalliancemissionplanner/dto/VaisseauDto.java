package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public record VaisseauDto(int id, String nom, int capacitePassagers) {

    public static VaisseauDto from(Vaisseau vaisseau) {
        return new VaisseauDto(vaisseau.id(), vaisseau.nom(), vaisseau.capacitePassagers());
    }

    public record Liste(List<VaisseauDto> vaisseaux) {
    }
}
