package com.league.league_infos.services.handler;

import com.league.league_infos.services.api.DataDragonService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VersionLolHandler {

    private final DataDragonService dataDragonService;

    public VersionLolHandler(DataDragonService dataDragonService) {
        this.dataDragonService = dataDragonService;
    }

    public String getLastVersion() {
        List<String> versions = dataDragonService.getAllNumVersionsLol();
        return !versions.isEmpty() ? versions.getFirst() : null;
    }
}
