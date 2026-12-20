package com.league.league_infos.services.handler;

import com.league.league_infos.dto.ChampionsPerCategorieDTO;
import com.league.league_infos.dto.FreeChampionsDTO;
import com.league.league_infos.dto.ddragon.ChampionDTO;
import com.league.league_infos.dto.ddragon.ChampionDataDTO;
import com.league.league_infos.services.api.ChampionsService;
import com.league.league_infos.services.api.DataDragonService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChampionsHandler {

    private final DataDragonService dataDragonService;
    private final ChampionsService championsService;
    private final VersionLolHandler versionLolHandler;

    public ChampionsHandler(DataDragonService dataDragonService, ChampionsService championsService, VersionLolHandler versionLolHandler) {
        this.dataDragonService = dataDragonService;
        this.championsService = championsService;
        this.versionLolHandler = versionLolHandler;
    }

    public ChampionsPerCategorieDTO getChampionsPerCategorie() {
        String lastVersion = this.versionLolHandler.getLastVersion();
        ChampionDataDTO champions = this.dataDragonService.getChampionsLol(lastVersion);

        if (champions == null) {
            return null;
        }

        FreeChampionsDTO freeChampionsDTO = this.championsService.getFreeChampionsInfos();

        List<Integer> idsFree = freeChampionsDTO.getFreeChampionIds();
        List<Integer> idsFreeForBeginner = freeChampionsDTO.getFreeChampionIdsForNewPlayers();

        List<ChampionDTO> free = new ArrayList<>();
        List<ChampionDTO> freeForBeginner = new ArrayList<>();
        List<ChampionDTO> all = new ArrayList<>();

        champions.getData().forEach((name, champ) -> {

            Integer championId = Integer.valueOf(champ.getKey());

            if (idsFree.contains(championId)) {
                free.add(champ);
            }

            if (idsFreeForBeginner.contains(championId)) {
                freeForBeginner.add(champ);
            }
            all.add(champ);
        });

        ChampionsPerCategorieDTO championsPerCategorieDTO = new ChampionsPerCategorieDTO();

        championsPerCategorieDTO.setFree(free);
        championsPerCategorieDTO.setFreeForBeginners(freeForBeginner);
        championsPerCategorieDTO.setAll(all);

        return championsPerCategorieDTO;
    }

}
