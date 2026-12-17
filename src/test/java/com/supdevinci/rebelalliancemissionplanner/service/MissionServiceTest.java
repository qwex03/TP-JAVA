package com.supdevinci.rebelalliancemissionplanner.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.exception.EquipageTropNombreuxException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionDejaTermineeException;
import com.supdevinci.rebelalliancemissionplanner.exception.RessourceException;
import com.supdevinci.rebelalliancemissionplanner.exception.RessourceIntrouvableException;
import com.supdevinci.rebelalliancemissionplanner.exception.VaisseauDejaEngageException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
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
        assertEquals(StatutMission.PLANIFIEE, mission.statut());
    }

    @Test
    void terminerUneMissionDejaTermineeEstRefuse() {
        service.terminerMission(1);

        assertThrows(MissionDejaTermineeException.class, () -> service.terminerMission(1));
    }

    @Test
    void terminerUneMissionIntrouvableEstRefuse() {
        assertThrows(RessourceIntrouvableException.class, () -> service.terminerMission(999));
    }

    @Test
    void equipageCapaciteMax() {
        service.supprimerMission(2);
        Mission mission = service.creerMission("Attaque", 1, 12, List.of(1));
 
        assertEquals(1, mission.equipage().size());
    }

    @Test
    void pasPlusDeQuatreMissionsEnCours() {
        VaisseauRepositoryInMemory vaisseauxAvecYWing = new VaisseauRepositoryInMemory() {
            @Override
            public Optional<Vaisseau> findById(int id) {
                return id == 99 ? Optional.of(new Vaisseau(99, "Y-wing", 1)) : super.findById(id);
            }
        };
        MissionService serviceTest = new MissionService(
                new MissionRepositoryInMemory(),
                new PlaneteRepositoryInMemory(),
                vaisseauxAvecYWing,
                new PersonnageRepositoryInMemory());

        serviceTest.creerMission("Quatrième", 1, 9, List.of(14));

        assertThrows(RessourceException.class,
                () -> serviceTest.creerMission("Cinquième", 1, 99, List.of(1)));
    }

    @Test
    void missionTermineeLibereUnePlace() {
        service.creerMission("Quatrième", 1, 9, List.of(14));
        service.terminerMission(1);

        Mission mission = service.creerMission("Cinquième", 1, 10, List.of(14));

        assertEquals(10, mission.vaisseau().id());
    }
}
