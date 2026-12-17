package com.supdevinci.rebelalliancemissionplanner.dto;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public record MissionListeDto(List<Mission> missions) {

    public MissionListeDto {
        missions = List.copyOf(missions);
    }
}
