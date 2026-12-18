package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;

import tools.jackson.databind.json.JsonMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import java.io.File;
import java.nio.file.Files;


@Repository
@ConditionalOnProperty(name = "stockage.type", havingValue = "file")
public class MissionRepositoryInFile implements MissionRepository {

    private final JsonMapper mapper;
    private final File missionsFile;

    public MissionRepositoryInFile(JsonMapper mapper,
                                   @Value("${stockage.chemin:data/missions.json}") String chemin) {
        this.mapper = mapper;
        this.missionsFile = new File(chemin);
        initialiserFichier();
    }

    private void initialiserFichier() {
        if (missionsFile.exists()) {
            return;
        }
        try {
            File dossier = missionsFile.getParentFile();
            if (dossier != null) {
                Files.createDirectories(dossier.toPath());
            }
            mapper.writeValue(missionsFile, new ArrayList<Mission>());
        } catch (Exception e) {
            throw new IllegalStateException("Impossible de créer le fichier " + missionsFile.getPath(), e);
        }
    }

    @Override
    public List<Mission> findAll() {
        if (!missionsFile.exists()) {
            return new ArrayList<>();
        }
        try {
            return new ArrayList<>(List.of(mapper.readValue(missionsFile, Mission[].class)));
        } catch (Exception e) {
            // On ne renvoie surtout pas une liste vide : sinon le prochain save() écraserait le fichier.
            throw new IllegalStateException("Impossible de lire le fichier " + missionsFile.getPath(), e);
        }
    }

    @Override
    public Optional<Mission> findById(int id) {
        return findAll().stream().filter(m -> m.id() == id).findFirst();
    }

    @Override
    public Mission save(Mission mission) {
        List<Mission> missions = findAll();
        missions.add(mission);
        try {
            mapper.writeValue(missionsFile, missions);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mission;
    }

    @Override
    public void deleteById(int id) {
        List<Mission> missions = findAll();
        missions.removeIf(m -> m.id() == id);
        try {
            mapper.writeValue(missionsFile, missions);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Mission terminerMission(int id) {
        List<Mission> missions = findAll();
        Optional<Mission> missionOptional = findById(id);
        if (missionOptional.isPresent()) {
            Mission mission = missionOptional.get();
            Mission missionTerminee = new Mission(mission.id(), mission.nom(), mission.planeteCible(), mission.vaisseau(), mission.equipage(), StatutMission.TERMINEE);
            missions.remove(mission);
            missions.add(missionTerminee);
            try {
                mapper.writeValue(missionsFile, missions);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return missionTerminee;
        } else {
            throw new IllegalArgumentException("Mission avec l'ID " + id + " introuvable.");
        }   
    }

}
