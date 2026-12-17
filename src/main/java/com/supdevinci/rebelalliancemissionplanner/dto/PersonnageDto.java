package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public record PersonnageDto(int id, String nom) {

    public static PersonnageDto from(Personnage personnage) {
        return new PersonnageDto(personnage.id(), personnage.nom());
    }

    public record Liste(List<PersonnageDto> personnages) {
    }
}
