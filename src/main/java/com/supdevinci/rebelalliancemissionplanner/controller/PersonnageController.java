package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.PersonnageListeDto;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;

import java.util.Optional;

@RestController
@RequestMapping("/api/personnages")

public class PersonnageController {

    private final PersonnageService service;

    public PersonnageController(PersonnageService service) {
        this.service = service;
    }
    
    @GetMapping
    public PersonnageListeDto lister() {
        return new PersonnageListeDto(service.listerPersonnages());
    }

    @GetMapping("/{id}")
    public Optional<Personnage> detail(@PathVariable Integer id) {
        return service.trouverPersonnage(id);
    }

}
