package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

import org.springframework.stereotype.Repository;

@Repository
public class MissionRepositoryInMemory implements MissionRepository {

    private final List<Mission> missions = new ArrayList<>();

    @Override
    public List<Mission> findAll() {
        return List.copyOf(missions);
    }

    @Override
    public Optional<Mission> findById(int id) {
        return missions.stream().filter(m -> m.id() == id).findFirst();
    }

    @Override
    public Mission save(Mission mission) {
        missions.add(mission);
        return mission;
    }
}
