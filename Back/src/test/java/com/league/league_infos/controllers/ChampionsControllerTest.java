package com.league.league_infos.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.league.league_infos.dto.ChampionsPerCategorieDTO;
import com.league.league_infos.dto.ddragon.ChampionDTO;
import com.league.league_infos.services.handler.ChampionsHandler;
import com.league.league_infos.services.handler.MostRecentChampionHandler;
import com.league.league_infos.services.riot.RiotChampionsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ChampionsController.class)
class ChampionsControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RiotChampionsService riotChampionsService;

    @MockitoBean
    private MostRecentChampionHandler mostRecentChampionHandler;

    @MockitoBean
    private ChampionsHandler championsHandler;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("should return dto and status Ok")
    void getFreeChampions_succes() throws Exception {
        // GIVEN
        ChampionsPerCategorieDTO championsPerCategorieDTO = new ChampionsPerCategorieDTO();
        championsPerCategorieDTO.setFree(List.of());
        championsPerCategorieDTO.setFreeForBeginners(List.of());
        championsPerCategorieDTO.setAll(List.of());

        when(championsHandler.getChampionsPerCategorie()).thenReturn(championsPerCategorieDTO);

        // WHEN + THEN
        mockMvc.perform(get("/champions/per-categories"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(championsPerCategorieDTO)));

        verify(championsHandler, times(1)).getChampionsPerCategorie();
    }

    @Test
    @DisplayName("should return dto and status Ok")
    void getMostrecentChampion_succes() throws Exception {
        // GIVEN
        ChampionDTO dto = new ChampionDTO();
        dto.setName("Shyvanna");

        when(mostRecentChampionHandler.getMostRecentChampion()).thenReturn(dto);

        // WHEN + THEN
        mockMvc.perform(get("/champions/mostRecent"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(dto)));

        verify(mostRecentChampionHandler, times(1)).getMostRecentChampion();
    }
}
