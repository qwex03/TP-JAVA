package com.supdevinci.rebelalliancemissionplanner.controller;


import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.CreerMissionDto;
import com.supdevinci.rebelalliancemissionplanner.dto.MissionListeDto;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

@RestController
@RequestMapping("/api/missions")
public class MissionController {

    private final MissionService service;

    public MissionController(MissionService service) {
        this.service = service;
    }
    
    @GetMapping
    public MissionListeDto lister() {
        return new MissionListeDto(service.listerMissions());
    }

    @GetMapping("/{id}")
    public Mission detail(@PathVariable Integer id) {
        return service.trouverMission(id);
    }
    
    @PostMapping
    public ResponseEntity<Mission> creer(@RequestBody CreerMissionDto dto) {
        Mission mission = service.creerMission(dto.nom(), dto.planeteId(), dto.vaisseauId(), dto.equipageIds());
        return ResponseEntity
                .created(URI.create("/api/missions/" + mission.id()))
                .body(mission);
    }

}
