package com.supdevinci.rebelalliancemissionplanner.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class MissionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void equipageTropNombreux_renvoie422() throws Exception {
        mockMvc.perform(post("/api/missions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Attaque","planeteId":1,"vaisseauId":12,"equipageIds":[1,18]}
                                """))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.title").value("Équipage trop nombreux"))
                .andExpect(jsonPath("$.detail", containsString("dépasse la capacité")));
    }

    @Test
    void missionIntrouvable_renvoie404() throws Exception {
        mockMvc.perform(get("/api/missions/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail", containsString("mission d'id 999")));
    }

    @Test
    void vaisseauDejaEngage_renvoie409() throws Exception {
        mockMvc.perform(post("/api/missions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Doublon","planeteId":1,"vaisseauId":10,"equipageIds":[14]}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Vaisseau déjà engagé"));
    }

    @Test
    void missionDejaTerminee_renvoie409() throws Exception {
        mockMvc.perform(post("/api/missions/3/terminer")).andExpect(status().isOk());

        mockMvc.perform(post("/api/missions/3/terminer"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Mission déjà terminée"));
    }

    @Test
    void terminerMissionIntrouvable_renvoie404() throws Exception {
        mockMvc.perform(post("/api/missions/999/terminer"))
                .andExpect(status().isNotFound());
    }

    @Test
    void erreurSpring_neFuitNiTraceNiNomDeClasse() throws Exception {
        mockMvc.perform(get("/api/missions/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(not(containsString("Exception"))))
                .andExpect(content().string(not(containsString("trace"))));
    }
}
