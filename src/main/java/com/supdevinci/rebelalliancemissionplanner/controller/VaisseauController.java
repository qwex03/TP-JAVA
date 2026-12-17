package com.supdevinci.rebelalliancemissionplanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supdevinci.rebelalliancemissionplanner.dto.VaisseauDto;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.VaisseauService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vaisseaux")
public class VaisseauController {

    private final VaisseauService service;

    public VaisseauController(VaisseauService service) {
        this.service = service;
    }

    @GetMapping
    public VaisseauDto.Liste lister() {
        List<VaisseauDto> vaisseaux = new ArrayList<>();
        for (Vaisseau vaisseau : service.listerVaisseaux()) {
            vaisseaux.add(VaisseauDto.from(vaisseau));
        }
        return new VaisseauDto.Liste(vaisseaux);
    }

    @GetMapping("/{id}")
    public Optional<VaisseauDto> detail(@PathVariable Integer id) {
        return service.trouverVaisseau(id).map(VaisseauDto::from);
    }

}
