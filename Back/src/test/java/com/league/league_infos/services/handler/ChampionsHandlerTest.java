package com.league.league_infos.services.handler;

import com.league.league_infos.dto.ChampionsPerCategorieDTO;
import com.league.league_infos.dto.FreeChampionsDTO;
import com.league.league_infos.dto.ddragon.ChampionDTO;
import com.league.league_infos.dto.ddragon.ChampionDataDTO;
import com.league.league_infos.services.api.ChampionsService;
import com.league.league_infos.services.api.DataDragonService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChampionsHandlerTest {

    @Mock
    private DataDragonService dataDragonService;
    @Mock
    private ChampionsService championsService;
    @Mock
    private VersionLolHandler versionLolHandler;

    @InjectMocks
    private ChampionsHandler championsHandler;

    @Test
    @DisplayName("Should get all champs sorted by categories free freForBeginners and all")
    void getChampionsPerCategorie_success_1() {
        // GIVEN
        FreeChampionsDTO freeChampionsDTO = new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1, 2))
                .freeChampionIdsForNewPlayers(List.of(3, 4))
                .build();

        ChampionDataDTO championDataDTO = this.generateChampionData();

        when(versionLolHandler.getLastVersion()).thenReturn("14.25.2");
        when(championsService.getFreeChampionsInfos()).thenReturn(freeChampionsDTO);
        when(dataDragonService.getChampionsLol(anyString())).thenReturn(championDataDTO);

        // WHEN
        ChampionsPerCategorieDTO championsPerCategorieDTO = championsHandler.getChampionsPerCategorie();

        // THEN
        assertThat(championsPerCategorieDTO).isNotNull();
        assertThat(championsPerCategorieDTO.getFree()).isNotEmpty().hasSize(2)
                .extracting("name", "key")
                .containsExactly(
                        tuple("Ahri", "1"),
                        tuple("Aatrox", "2")
                );

        assertThat(championsPerCategorieDTO.getFreeForBeginners()).isNotEmpty().hasSize(2)
                .extracting("name", "key")
                .containsExactly(
                        tuple("Ashe", "3"),
                        tuple("Janna", "4")
                );

        assertThat(championsPerCategorieDTO.getAll()).isNotEmpty().hasSize(6)
                .extracting("name", "key")
                .containsExactlyInAnyOrder(
                        tuple("Ahri", "1"),
                        tuple("Aatrox", "2"),
                        tuple("Ashe", "3"),
                        tuple("Janna", "4"),
                        tuple("Shyvana", "5"),
                        tuple("Garen", "6")
                );

        verify(versionLolHandler).getLastVersion();
        verify(championsService).getFreeChampionsInfos();
        verify(dataDragonService).getChampionsLol("14.25.2");
    }

    @Test
    @DisplayName("Should return null if dataDragonService.getChampionsLol return null")
    void getChampionsPerCategorie_success_2() {
        // GIVEN
        FreeChampionsDTO freeChampionsDTO = new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1, 2))
                .freeChampionIdsForNewPlayers(List.of(3, 4))
                .build();

        ChampionDataDTO championDataDTO = this.generateChampionData();

        when(versionLolHandler.getLastVersion()).thenReturn("14.25.2");
        when(dataDragonService.getChampionsLol(anyString())).thenReturn(null);

        // WHEN
        ChampionsPerCategorieDTO championsPerCategorieDTO = championsHandler.getChampionsPerCategorie();

        // THEN
        assertThat(championsPerCategorieDTO).isNull();
        verify(versionLolHandler).getLastVersion();
        verify(championsService, never()).getFreeChampionsInfos();
        verify(dataDragonService).getChampionsLol("14.25.2");
    }

    private ChampionDataDTO generateChampionData() {
        Map<String, ChampionDTO> data = new HashMap<>();

        ChampionDTO champ1 = new ChampionDTO();
        champ1.setName("Ahri");
        champ1.setKey("1");
        data.put("Ahri", champ1);

        ChampionDTO champ2 = new ChampionDTO();
        champ2.setName("Aatrox");
        champ2.setKey("2");
        data.put("Aatrox", champ2);

        ChampionDTO champ3 = new ChampionDTO();
        champ3.setName("Ashe");
        champ3.setKey("3");
        data.put("Ashe", champ3);

        ChampionDTO champ4 = new ChampionDTO();
        champ4.setName("Janna");
        champ4.setKey("4");
        data.put("Janna", champ4);

        ChampionDTO champ5 = new ChampionDTO();
        champ5.setName("Shyvana");
        champ5.setKey("5");
        data.put("Shyvana", champ5);

        ChampionDTO champ6 = new ChampionDTO();
        champ6.setName("Garen");
        champ6.setKey("6");
        data.put("Garen", champ6);

        var champData = new ChampionDataDTO();
        champData.setVersion("14.25.2");
        champData.setData(data);
        return champData;
    }
}
