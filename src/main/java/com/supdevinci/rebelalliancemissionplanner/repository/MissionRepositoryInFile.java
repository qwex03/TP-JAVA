package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;

import tools.jackson.databind.json.JsonMapper;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import java.io.File;
import java.nio.file.Files;


@Repository
@Primary
public class MissionRepositoryInFile implements MissionRepository {
    
    private final JsonMapper mapper;
    private static final File MISSIONS_FILE = new File("data/missions.json");
    
    public MissionRepositoryInFile(JsonMapper mapper) {
        this.mapper = mapper;
        initialiserFichier();
    }

    private void initialiserFichier() {
        if (MISSIONS_FILE.exists()) {
            return;
        }
        try {
            File dossier = MISSIONS_FILE.getParentFile();
            if (dossier != null) {
                Files.createDirectories(dossier.toPath());
            }
            mapper.writeValue(MISSIONS_FILE, new ArrayList<Mission>());
        } catch (Exception e) {
            throw new IllegalStateException("Impossible de créer le fichier " + MISSIONS_FILE.getPath(), e);
        }
    }

    @Override
    public List<Mission> findAll() {
        List<Mission> missions = new ArrayList<>();
        if (!MISSIONS_FILE.exists()) {
            return missions;
        }
        try {
            missions = new ArrayList<>(List.of(mapper.readValue(MISSIONS_FILE, Mission[].class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return missions;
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
            mapper.writeValue(MISSIONS_FILE, missions);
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
            mapper.writeValue(MISSIONS_FILE, missions);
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
                mapper.writeValue(MISSIONS_FILE, missions);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return missionTerminee;
        } else {
            throw new IllegalArgumentException("Mission avec l'ID " + id + " introuvable.");
        }   
    }

}
