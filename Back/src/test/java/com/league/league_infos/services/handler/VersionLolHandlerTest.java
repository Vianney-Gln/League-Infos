package com.league.league_infos.services.handler;

import com.league.league_infos.services.datadragon.DataDragonServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VersionLolHandlerTest {

    @InjectMocks
    private VersionLolHandler versionLolHandler;

    @Mock
    private DataDragonServiceImpl dataDragonService;

    @Test
    @DisplayName("Should return last lol version")
    void getLastVersion_sucess_1() {
        // GIVEN
        when(dataDragonService.getAllNumVersionsLol()).thenReturn(List.of("1.2", "1.1", "1.0"));

        // WHEN
        String version = versionLolHandler.getLastVersion();

        // THEN
        assertThat(version).isEqualTo("1.2");
        verify(dataDragonService).getAllNumVersionsLol();
    }

    @Test
    @DisplayName("Should return null")
    void getLastVersion_sucess_2() {
        // GIVEN
        when(dataDragonService.getAllNumVersionsLol()).thenReturn(List.of());

        // WHEN
        String version = versionLolHandler.getLastVersion();

        // THEN
        assertThat(version).isNull();
        verify(dataDragonService).getAllNumVersionsLol();
    }
}
