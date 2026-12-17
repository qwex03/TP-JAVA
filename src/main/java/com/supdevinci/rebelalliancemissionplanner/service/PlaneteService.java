package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;


@Service
public class PlaneteService {
    
    private final PlaneteRepository planetes;

    public PlaneteService(PlaneteRepository planetes) {
        this.planetes = planetes;
    }

    public Optional<Planete> trouverPlanete(int id) {
        return planetes.findById(id);
    }

    public List<Planete> listerPlanetes() {
        return planetes.findAll();
    }

}
