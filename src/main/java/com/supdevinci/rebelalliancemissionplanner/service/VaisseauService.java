package com.supdevinci.rebelalliancemissionplanner.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.supdevinci.rebelalliancemissionplanner.exception.RessourceIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;


@Service
public class VaisseauService {

    private final VaisseauRepository vaisseaux;

    public VaisseauService(VaisseauRepository vaisseaux) {
        this.vaisseaux = vaisseaux;
    }

    public Vaisseau trouverVaisseau(int id) {
        return vaisseaux.findById(id).orElseThrow(() -> new RessourceIntrouvableException("vaisseau", id));
    }

    public List<Vaisseau> listerVaisseaux() {
        return vaisseaux.findAll();
    }

}
