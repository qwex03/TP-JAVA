package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;


@Service
public class VaisseauService {

    private final VaisseauRepository vaisseaux;

    public VaisseauService(VaisseauRepository vaisseaux) {
        this.vaisseaux = vaisseaux;
    }

    public Optional<Vaisseau> trouverVaisseau(int id) {
        return vaisseaux.findById(id);
    }

    public List<Vaisseau> listerVaisseaux() {
        return vaisseaux.findAll();
    }

}
