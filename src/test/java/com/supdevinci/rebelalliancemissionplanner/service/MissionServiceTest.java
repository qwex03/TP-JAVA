package com.supdevinci.rebelalliancemissionplanner.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.RessourceIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepositoryInMemory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MissionServiceTest {
    private MissionService service;

    @BeforeEach
    void setUp() {
        service = new MissionService(
                new MissionRepositoryInMemory(),
                new PlaneteRepositoryInMemory(),
                new VaisseauRepositoryInMemory(),
                new PersonnageRepositoryInMemory());
    }

    @Test
    void creerMission_ok() {
        Mission mission = service.creerMission("Sauver Leia", 1, 9, List.of(14));

        assertEquals("Sauver Leia", mission.nom());
        assertEquals(mission, service.trouverMission(mission.id()));
        assertEquals(4, service.listerMissions().size());
    }

    @Test
    void planeteInexistante() {
        assertThrows(RessourceIntrouvableException.class,
                () -> service.creerMission("Mission", 999, 10, List.of(14)));
    }

    @Test
    void vaisseauInexistant() {
        assertThrows(RessourceIntrouvableException.class,
                () -> service.creerMission("Mission", 1, 999, List.of(14)));
    }

    @Test
    void personnageInexistant() {
        assertThrows(RessourceIntrouvableException.class,
                () -> service.creerMission("Mission", 1, 10, List.of(999)));
    }

    @Test
    void equipageTropNombreux() {
        assertThrows(EquipageTropNombreuxException.class,
                () -> service.creerMission("Attaque", 1, 12, List.of(1, 18)));
    }

    @Test
    void vaisseauDejaEngage() {
        service.creerMission("Première", 1, 9, List.of(14));

        assertThrows(VaisseauDejaEngageException.class,
                () -> service.creerMission("Seconde", 1, 9, List.of(1)));
    }

    @Test
    void missionTermineeLibereLeVaisseau() {
        assertThrows(VaisseauDejaEngageException.class,
                () -> service.creerMission("Avant", 1, 10, List.of(14)));

        service.terminerMission(1);
        Mission mission = service.creerMission("Après", 1, 10, List.of(14));

        assertEquals(10, mission.vaisseau().id());
        assertEquals(false, mission.terminee());
    }

    @Test
    void equipageCapaciteMax() {
        service.supprimerMission(2);
        Mission mission = service.creerMission("Attaque", 1, 12, List.of(1));
 
        assertEquals(1, mission.equipage().size());
    }
}
