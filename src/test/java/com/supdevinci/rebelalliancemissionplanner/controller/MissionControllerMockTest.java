package com.supdevinci.rebelalliancemissionplanner.controller;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

@WebMvcTest(MissionController.class)
class MissionControllerMockTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MissionService service;

    @Test
    void creerMission_renvoie201AvecLaMission() throws Exception {
        //Given
        Mission mission = new Mission(
                42,
                "Raid sur Scarif",
                new Planete(1, "Scarif"),
                new Vaisseau(5, "Faucon Millenium", 6),
                List.of(new Personnage(1, "Han Solo"), new Personnage(2, "Chewbacca")),
                StatutMission.PLANIFIEE);

        when(service.creerMission(anyString(), anyInt(), anyInt(), anyList())).thenReturn(mission);
        
        //when
        mockMvc.perform(post("/api/missions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Raid sur Scarif","planeteId":1,"vaisseauId":5,"equipageIds":[1,2]}
                                """))
                //then
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/missions/42"))
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.nom").value("Raid sur Scarif"))
                .andExpect(jsonPath("$.planeteCible.nom").value("Scarif"))
                .andExpect(jsonPath("$.vaisseau.nom").value("Faucon Millenium"))
                .andExpect(jsonPath("$.equipage.length()").value(2))
                .andExpect(jsonPath("$.statut").value("Planifiée"));

    }
}
