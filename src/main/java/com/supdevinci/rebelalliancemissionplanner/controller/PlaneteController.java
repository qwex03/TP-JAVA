package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.PlaneteDto;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.service.PlaneteService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/planetes")

public class PlaneteController {

    private final PlaneteService service;

    public PlaneteController(PlaneteService service) {
        this.service = service;
    }
    
    @GetMapping
    public PlaneteDto.Liste lister() {
        List<PlaneteDto> planetes = new ArrayList<>();
        for (Planete planete : service.listerPlanetes()) {
            planetes.add(PlaneteDto.from(planete));
        }
        return new PlaneteDto.Liste(planetes);
    }

    @GetMapping("/{id}")
    public Optional<PlaneteDto> detail(@PathVariable Integer id) {
        return service.trouverPlanete(id).map(PlaneteDto::from);
    }

}
