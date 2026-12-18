package com.supdevinci.rebelalliancemissionplanner.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class MissionControllerSpringBootTest {
    
    @Autowired MockMvc mvc;
    
    @Test
    void retourneMissionExistant() throws Exception {

        mvc.perform(get("/api/missions/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nom").value("Sauvetage de la princesse"))
            .andExpect(jsonPath("$.equipage.length()").value(3))
            .andExpect(jsonPath("$.equipage[0].nom").value("Han Solo"));
    }
}
