package com.league.league_infos.controllers;

import com.league.league_infos.services.handler.VersionLolHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionsLolController {

    private final VersionLolHandler versionLolHandler;

    public VersionsLolController(VersionLolHandler versionLolHandler) {
        this.versionLolHandler = versionLolHandler;
    }

    @GetMapping("versions/last")
    public ResponseEntity<String> getLastLolVersion() {
        return ResponseEntity.ok(this.versionLolHandler.getLastVersion());
    }
}
