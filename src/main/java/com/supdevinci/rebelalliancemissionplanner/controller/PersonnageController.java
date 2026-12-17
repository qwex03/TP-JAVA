package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.PersonnageDto;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.PersonnageService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personnages")

public class PersonnageController {

    private final PersonnageService service;

    public PersonnageController(PersonnageService service) {
        this.service = service;
    }
    
    @GetMapping
    public PersonnageDto.Liste lister() {
        List<PersonnageDto> personnages = new ArrayList<>();
        for (Personnage personnage : service.listerPersonnages()) {
            personnages.add(PersonnageDto.from(personnage));
        }
        return new PersonnageDto.Liste(personnages);
    }

    @GetMapping("/{id}")
    public Optional<PersonnageDto> detail(@PathVariable Integer id) {
        return service.trouverPersonnage(id).map(PersonnageDto::from);
    }

}
