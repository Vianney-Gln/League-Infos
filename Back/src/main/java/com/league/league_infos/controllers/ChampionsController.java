package com.league.league_infos.controllers;

import com.league.league_infos.dto.ChampionsPerCategorieDTO;
import com.league.league_infos.dto.ddragon.ChampionDTO;
import com.league.league_infos.services.handler.ChampionsHandler;
import com.league.league_infos.services.handler.MostRecentChampionHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChampionsController {

    private final MostRecentChampionHandler mostRecentChampionHandler;
    private final ChampionsHandler championsHandler;

    @Autowired
    public ChampionsController(MostRecentChampionHandler mostRecentChampionHandler, ChampionsHandler championsHandler) {
        this.mostRecentChampionHandler = mostRecentChampionHandler;
        this.championsHandler = championsHandler;
    }

    @GetMapping("champions/per-categories")
    public ResponseEntity<ChampionsPerCategorieDTO> getChampionsPerCategorie() {
        return ResponseEntity.ok(this.championsHandler.getChampionsPerCategorie());
    }

    @GetMapping("champions/mostRecent")
    public ResponseEntity<ChampionDTO> getMostrecentChampion() {
        return ResponseEntity.ok(this.mostRecentChampionHandler.getMostRecentChampion());
    }
}
