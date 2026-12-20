package com.league.league_infos.services.riot;

import com.league.league_infos.cache.FreeChampionsCache;
import com.league.league_infos.common.constants.ApiRiotUrls;
import com.league.league_infos.common.exceptions.BusinessException;
import com.league.league_infos.dto.FreeChampionsDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RiotChampionsServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private FreeChampionsCache freeChampionsCache;

    @InjectMocks
    private RiotChampionsService championService;

    @Test
    @DisplayName("Doit contacter l'api riot game et retourner un FreeChampionsDTO si aucune donnée présente en cache")
    void getFreeChampionsInfos_succes() {
        // GIVEN
        FreeChampionsDTO mockResponse = new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1, 2, 3))
                .freeChampionIdsForNewPlayers(List.of(4, 5, 6))
                .build();

        when(this.freeChampionsCache.get()).thenReturn(null);

        ResponseEntity<FreeChampionsDTO> responseEntity = ResponseEntity.ok(mockResponse);
        when(restTemplate.exchange(ApiRiotUrls.CHAMPION_ROTATIONS_API_URL, HttpMethod.GET, null, FreeChampionsDTO.class)).thenReturn(responseEntity);

        // WHEN
        FreeChampionsDTO result = championService.getFreeChampionsInfos();

        // THEN
        assertThat(result).isNotNull();
        assertThat(result.getFreeChampionIds()).contains(1, 2, 3);
        assertThat(result.getFreeChampionIdsForNewPlayers()).contains(4, 5, 6);
    }

    @Test
    @DisplayName("Doit contacter l'api riot game, si le cache est vide et retourner une exception si un des resultat est null")
    void getFreeChampionsInfos_fail_1() {
        // GIVEN
        FreeChampionsDTO mockResponse = new FreeChampionsDTO.Builder()
                .freeChampionIds(null)
                .freeChampionIdsForNewPlayers(null)
                .build();

        when(this.freeChampionsCache.get()).thenReturn(null);
        when(freeChampionsCache.isEmpty()).thenReturn(true);

        ResponseEntity<FreeChampionsDTO> responseEntity = ResponseEntity.ok(mockResponse);
        when(restTemplate.exchange(ApiRiotUrls.CHAMPION_ROTATIONS_API_URL, HttpMethod.GET, null, FreeChampionsDTO.class)).thenReturn(responseEntity);

        // WHEN + THEN
        assertThatThrownBy(() -> championService.getFreeChampionsInfos())
                .isInstanceOf(BusinessException.class)
                .hasMessage("Fonctionalité temporairement indisponible, veuillez réesayer utltérieurement");
    }

    @Test
    @DisplayName("Doit contacter l'api riot game et retourner une exception si erreur côté api Riot Game et que le cache est vide")
    void getFreeChampionsInfos_fail_2() {
        // GIVEN
        when(this.freeChampionsCache.get()).thenReturn(null);
        when(freeChampionsCache.isEmpty()).thenReturn(true);
        when(restTemplate.exchange(ApiRiotUrls.CHAMPION_ROTATIONS_API_URL, HttpMethod.GET, null, FreeChampionsDTO.class)).thenThrow(new RuntimeException("Service unavailable"));

        // WHEN + THEN
        assertThatThrownBy(() -> championService.getFreeChampionsInfos())
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Service unavailable");
    }
}
