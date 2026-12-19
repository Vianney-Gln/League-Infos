package com.league.league_infos.controllers;

import com.league.league_infos.services.handler.VersionLolHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VersionsLolController.class)
public class VersionsLolControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VersionLolHandler versionLolHandler;

    @Test
    @DisplayName("should return last Lol version")
    void getSummonerByPuuid_succes() throws Exception {
        // GIVEN
        when(versionLolHandler.getLastVersion()).thenReturn("1.2");

        // WHEN + THEN
        mockMvc.perform(get("/versions/last"))
                .andExpect(status().isOk())
                .andExpect(content().json("1.2"));

        verify(versionLolHandler).getLastVersion();
    }
}
