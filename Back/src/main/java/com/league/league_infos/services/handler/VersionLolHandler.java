package com.league.league_infos.services.handler;

import com.league.league_infos.services.api.DataDragonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VersionLolHandler {

    private final DataDragonService dataDragonService;
    private static final Logger LOGGER = LoggerFactory.getLogger(VersionLolHandler.class);

    public VersionLolHandler(DataDragonService dataDragonService) {
        this.dataDragonService = dataDragonService;
    }

    public String getLastVersion() {
        LOGGER.info("Récupération de la version la plus récente de League Of Legend ...");
        List<String> versions = dataDragonService.getAllNumVersionsLol();
        String version = !versions.isEmpty() ? versions.getFirst() : null;
        LOGGER.info("Version récupérée: {}", version);
        return version;
    }
}
