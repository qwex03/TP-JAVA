package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

public record CreerMissionDto(String nom, int planeteId, int vaisseauId, List<Integer> equipageIds) {

    public CreerMissionDto {
        equipageIds = equipageIds == null ? List.of() : List.copyOf(equipageIds);
    }
}
