package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public interface MissionRepository {

    List<Mission> findAll();

    Optional<Mission> findById(int id);

    Mission save(Mission mission);

    void deleteById(int id);

    Mission terminerMission(int id);
}
