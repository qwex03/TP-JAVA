package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;


@Service
public class PersonnageService {
    
    private final PersonnageRepository personnages;

    public PersonnageService(PersonnageRepository personnages) {
        this.personnages = personnages;
    }

    public Optional<Personnage> trouverPersonnage(int id) {
        return personnages.findById(id);
    }

    public List<Personnage> listerPersonnages() {
        return personnages.findAll();
    }

}
