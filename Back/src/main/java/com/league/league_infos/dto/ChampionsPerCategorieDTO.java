package com.league.league_infos.dto;

import com.league.league_infos.dto.ddragon.ChampionDTO;

import java.util.List;

public class ChampionsPerCategorieDTO {
    private List<ChampionDTO> free;
    private List<ChampionDTO> freeForBeginners;
    private List<ChampionDTO> all;

    public List<ChampionDTO> getFree() {
        return free;
    }

    public void setFree(List<ChampionDTO> free) {
        this.free = free;
    }

    public List<ChampionDTO> getFreeForBeginners() {
        return freeForBeginners;
    }

    public void setFreeForBeginners(List<ChampionDTO> freeForbeginners) {
        this.freeForBeginners = freeForbeginners;
    }

    public List<ChampionDTO> getAll() {
        return all;
    }

    public void setAll(List<ChampionDTO> other) {
        this.all = other;
    }
}
