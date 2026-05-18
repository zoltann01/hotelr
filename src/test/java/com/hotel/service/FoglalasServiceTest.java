package com.hotel.service;

import com.hotel.entity.Foglalas;
import com.hotel.repository.FoglalasRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FoglalasServiceTest {

    @Mock
    private FoglalasRepository foglalasRepository;

    @InjectMocks
    private FoglalasService foglalasService;

    private Foglalas foglalas;

    @BeforeEach
    void setUp() {
        foglalas = new Foglalas();
        foglalas.setId(1L);
        foglalas.setStatusz("aktiv");
        foglalas.setOsszesen(24000.0);
    }

    @Test
    void getAllFoglalasReturnsRepositoryData() {
        when(foglalasRepository.findAll()).thenReturn(List.of(foglalas));

        List<Foglalas> result = foglalasService.getAllFoglalas();

        assertNotNull(result);
        assertTrue(result.size() == 1);
    }

    @Test
    void getFoglalasByIdReturnsOptionalFromRepository() {
        when(foglalasRepository.findById(1L)).thenReturn(Optional.of(foglalas));

        Optional<Foglalas> result = foglalasService.getFoglalasById(1L);

        assertTrue(result.isPresent());
        assertSame(foglalas, result.get());
    }

    @Test
    void updateFoglalasReturnsNullWhenMissing() {
        when(foglalasRepository.existsById(2L)).thenReturn(false);

        Foglalas result = foglalasService.updateFoglalas(2L, foglalas);

        assertTrue(result == null);
        verify(foglalasRepository, never()).save(foglalas);
    }

    @Test
    void deleteFoglalasReturnsFalseWhenMissing() {
        when(foglalasRepository.existsById(3L)).thenReturn(false);

        boolean result = foglalasService.deleteFoglalas(3L);

        assertFalse(result);
        verify(foglalasRepository, never()).deleteById(3L);
    }
}
