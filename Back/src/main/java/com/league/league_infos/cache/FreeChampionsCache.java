package com.league.league_infos.cache;

import com.league.league_infos.dto.FreeChampionsDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class FreeChampionsCache {

    private FreeChampionsDTO freeChampionsDTOCached;
    private static final long CACHE_DURATION_HOURS = 12;
    private static final Logger LOGGER = LoggerFactory.getLogger(FreeChampionsCache.class);
    private LocalDateTime lastSuccessfulFetch;

    public synchronized FreeChampionsDTO get() {
        boolean cacheEmpty = freeChampionsDTOCached == null;
        boolean cacheExpired = !cacheEmpty && lastSuccessfulFetch.plusHours(CACHE_DURATION_HOURS).isBefore(LocalDateTime.now());

        if (cacheEmpty || cacheExpired) {
            LOGGER.info("Cache champions vide ou expiré");
            return null;
        }

        LOGGER.info("Utilisation du cache champions");

        return freeChampionsDTOCached;
    }

    public synchronized void update(FreeChampionsDTO champions) {
        this.freeChampionsDTOCached = champions;
        this.lastSuccessfulFetch = LocalDateTime.now();

        LOGGER.info("Cache champions mis à jour");
    }

    public synchronized boolean isEmpty() {
        return freeChampionsDTOCached == null;
    }

    public synchronized FreeChampionsDTO getStaleData() {
        return freeChampionsDTOCached;
    }
}
