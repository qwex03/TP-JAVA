package com.supdevinci.rebelalliancemissionplanner.controller;


import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.MissionDto;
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
    public MissionDto.Liste lister() {
        List<MissionDto> missions = new ArrayList<>();
        for (Mission mission : service.listerMissions()) {
            missions.add(MissionDto.from(mission));
        }
        return new MissionDto.Liste(missions);
    }

    @GetMapping("/{id}")
    public MissionDto detail(@PathVariable Integer id) {
        return MissionDto.from(service.trouverMission(id));
    }
    
    @PostMapping
    public ResponseEntity<MissionDto> creer(@RequestBody MissionDto.Creer dto) {
        Mission mission = service.creerMission(dto.nom(), dto.planeteId(), dto.vaisseauId(), dto.equipageIds());
        return ResponseEntity
                .created(URI.create("/api/missions/" + mission.id()))
                .body(MissionDto.from(mission));
    }

    @PostMapping("/{id}/terminer")
    public ResponseEntity<MissionDto> terminer(@PathVariable Integer id) {
        Mission mission = service.terminerMission(id);
        return ResponseEntity.ok(MissionDto.from(mission));
    }

}
