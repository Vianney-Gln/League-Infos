package com.league.league_infos.services.riot;

import com.league.league_infos.cache.FreeChampionsCache;
import com.league.league_infos.common.constants.ApiRiotUrls;
import com.league.league_infos.common.exceptions.BusinessException;
import com.league.league_infos.dto.FreeChampionsDTO;
import com.league.league_infos.services.api.ChampionsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static com.league.league_infos.common.constants.ErrorMessagesEnum.ERROR_BUSINESS_4;

@Service
public class RiotChampionsService implements ChampionsService {

    private final RestTemplate restTemplate;
    private static final Logger LOGGER = LoggerFactory.getLogger(RiotChampionsService.class);
    private final FreeChampionsCache freeChampionsCache;

    @Autowired
    public RiotChampionsService(@Qualifier("riotRestTemplate") RestTemplate restTemplate, FreeChampionsCache freeChampionsCache) {
        this.restTemplate = restTemplate;
        this.freeChampionsCache = freeChampionsCache;
    }

    @Override
    public FreeChampionsDTO getFreeChampionsInfos() {
        LOGGER.info("Début récupération de la rotation des champions");
        FreeChampionsDTO cachedData = this.freeChampionsCache.get();

        if (cachedData != null) {
            LOGGER.info("Récupération rotation des champions via cache effectuée avec succes!");
            return cachedData;
        }

        try {
            FreeChampionsDTO riotResponse = restTemplate.exchange(
                    ApiRiotUrls.CHAMPION_ROTATIONS_API_URL,
                    HttpMethod.GET,
                    null,
                    FreeChampionsDTO.class
            ).getBody();

            if (riotResponse == null) {
                throw new BusinessException(ERROR_BUSINESS_4.getLibelle(), HttpStatus.BAD_GATEWAY);
            }

            if (riotResponse.getFreeChampionIds() == null || riotResponse.getFreeChampionIdsForNewPlayers() == null) {
                LOGGER.error("La rotation des champions n'a pas pu être récupérée via api Riot game: {}", ERROR_BUSINESS_4);
                throw new BusinessException(ERROR_BUSINESS_4.getLibelle(), HttpStatus.BAD_GATEWAY);
            }

            this.freeChampionsCache.update(riotResponse);
            LOGGER.info("Récupération rotation des champions via Riot api effectuée avec succes!");
            return riotResponse;

        } catch (Exception e) {
            LOGGER.error("Une erreur s'est produite lors de la rotation des champions via api Riot game: {}", e.getMessage());

            if (!this.freeChampionsCache.isEmpty()) {
                LOGGER.info("Utilisation de l'ancien cache");
                return this.freeChampionsCache.getStaleData();
            }
            throw new BusinessException(e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
