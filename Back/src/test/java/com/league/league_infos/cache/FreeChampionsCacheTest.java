package com.league.league_infos.cache;

import com.league.league_infos.dto.FreeChampionsDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FreeChampionsCacheTest {

    private final FreeChampionsCache freeChampionsCache = new FreeChampionsCache();

    @Test
    @DisplayName("Should return null case empty")
    void get_success_1() {
        // GIVEN + WHEN + THEN
        assertThat(this.freeChampionsCache.get()).isNull();
    }

    @Test
    @DisplayName("Should return null case expired")
    void get_success_2() {
        // GIVEN
        ReflectionTestUtils.setField(freeChampionsCache, "freeChampionsDTOCached", new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1))
                .freeChampionIdsForNewPlayers(List.of(2))
                .build()
        );

        ReflectionTestUtils.setField(
                freeChampionsCache,
                "lastSuccessfulFetch",
                LocalDateTime.now().minusHours(13)
        );

        //WHEN + THEN
        assertThat(this.freeChampionsCache.get()).isNull();
    }

    @Test
    @DisplayName("Should return cached data")
    void get_success_3() {
        // GIVEN
        ReflectionTestUtils.setField(freeChampionsCache, "freeChampionsDTOCached", new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1))
                .freeChampionIdsForNewPlayers(List.of(2))
                .build()
        );

        ReflectionTestUtils.setField(
                freeChampionsCache,
                "lastSuccessfulFetch",
                LocalDateTime.now().minusHours(8)
        );

        // WHEN
        FreeChampionsDTO cache = this.freeChampionsCache.get();

        // THEN
        assertThat(cache).isNotNull();
        assertThat(cache.getFreeChampionIds()).containsExactly(1);
        assertThat(cache.getFreeChampionIdsForNewPlayers()).containsExactly(2);
    }

    @Test
    @DisplayName("Should update cache")
    void update_success() {
        // GIVEN
        ReflectionTestUtils.setField(freeChampionsCache, "freeChampionsDTOCached", new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1))
                .freeChampionIdsForNewPlayers(List.of(2))
                .build()
        );

        FreeChampionsDTO freshData = new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(3))
                .freeChampionIdsForNewPlayers(List.of(4))
                .build();

        // WHEN
        this.freeChampionsCache.update(freshData);

        // THEN
        FreeChampionsDTO updatedData = freeChampionsCache.get();
        assertThat(updatedData).isNotNull();
        assertThat(updatedData.getFreeChampionIds()).containsExactly(3);
        assertThat(updatedData.getFreeChampionIdsForNewPlayers()).containsExactly(4);
        assertThat(ReflectionTestUtils.getField(freeChampionsCache, "lastSuccessfulFetch")).isNotNull();
    }

    @Test
    @DisplayName("Should return true case freeChampionsDTOCached null")
    void isEmpty_success_1() {
        // GIVEN + WHEN + THEN
        assertThat(this.freeChampionsCache.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("Should return false case freeChampionsDTOCached not null")
    void isEmpty_success_2() {
        // GIVEN
        ReflectionTestUtils.setField(freeChampionsCache, "freeChampionsDTOCached", new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1))
                .freeChampionIdsForNewPlayers(List.of(2))
                .build()
        );

        // + WHEN + THEN
        assertThat(this.freeChampionsCache.isEmpty()).isFalse();
    }

    @Test
    @DisplayName("Should return cached data case null")
    void getStaleData_success_1() {
        // GIVEN + WHEN + THEN
        assertThat(this.freeChampionsCache.getStaleData()).isNull();
    }

    @Test
    @DisplayName("Should return false case freeChampionsDTOCached not null")
    void getStaleData_success_2() {
        // GIVEN
        ReflectionTestUtils.setField(freeChampionsCache, "freeChampionsDTOCached", new FreeChampionsDTO.Builder()
                .freeChampionIds(List.of(1))
                .freeChampionIdsForNewPlayers(List.of(2))
                .build()
        );

        // WHEN
        FreeChampionsDTO staleData = this.freeChampionsCache.getStaleData();

        // + THEN
        assertThat(staleData).isNotNull();
        assertThat(staleData.getFreeChampionIds()).containsExactly(1);
        assertThat(staleData.getFreeChampionIdsForNewPlayers()).containsExactly(2);
    }
}
