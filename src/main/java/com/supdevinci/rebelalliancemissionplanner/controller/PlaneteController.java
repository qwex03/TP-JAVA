package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.PlaneteListeDto;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.service.PlaneteService;

import java.util.Optional;

@RestController
@RequestMapping("/api/planetes")

public class PlaneteController {

    private final PlaneteService service;

    public PlaneteController(PlaneteService service) {
        this.service = service;
    }
    
    @GetMapping
    public PlaneteListeDto lister() {
        return new PlaneteListeDto(service.listerPlanetes());
    }

    @GetMapping("/{id}")
    public Optional<Planete> detail(@PathVariable Integer id) {
        return service.trouverPlanete(id);
    }

}
