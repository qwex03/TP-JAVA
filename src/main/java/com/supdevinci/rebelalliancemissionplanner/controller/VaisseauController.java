package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.VaisseauListeDto;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.VaisseauService;

import java.util.Optional;

@RestController
@RequestMapping("/api/vaisseaux")
public class VaisseauController {

    private final VaisseauService service;

    public VaisseauController(VaisseauService service) {
        this.service = service;
    }

    @GetMapping
    public VaisseauListeDto lister() {
        return new VaisseauListeDto(service.listerVaisseaux());
    }

    @GetMapping("/{id}")
    public Optional<Vaisseau> detail(@PathVariable Integer id) {
        return service.trouverVaisseau(id);
    }

}
