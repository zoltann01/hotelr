package com.hotel.service;

import com.hotel.entity.Szoba;
import com.hotel.repository.SzobaRepository;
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
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class SzobaServiceTest {

    @Mock
    private SzobaRepository szobaRepository;

    @InjectMocks
    private SzobaService szobaService;

    private Szoba szoba;

    @BeforeEach
    void setUp() {
        szoba = new Szoba();
        szoba.setId(1L);
        szoba.setSzobaszam("101");
        szoba.setTippus("egyagyas");
        szoba.setKapacitas(1);
        szoba.setAr(12000.0);
        szoba.setLeiras("Csendes szoba");
    }

    @Test
    void getAllSzobaReturnsRepositoryData() {
        when(szobaRepository.findAll()).thenReturn(List.of(szoba));

        List<Szoba> result = szobaService.getAllSzoba();

        assertNotNull(result);
        assertTrue(result.size() == 1);
    }

    @Test
    void updateSzobaReturnsSavedRoomWhenExists() {
        Szoba ujSzoba = new Szoba();
        ujSzoba.setSzobaszam("202");
        ujSzoba.setTippus("ketagyas");
        ujSzoba.setKapacitas(2);
        ujSzoba.setAr(20000.0);
        ujSzoba.setLeiras("Uj leiras");

        when(szobaRepository.existsById(1L)).thenReturn(true);
        when(szobaRepository.save(ujSzoba)).thenReturn(ujSzoba);

        Szoba result = szobaService.updateSzoba(1L, ujSzoba);

        assertSame(ujSzoba, result);
        verify(szobaRepository).save(ujSzoba);
    }

    @Test
    void updateSzobaReturnsNullWhenMissing() {
        when(szobaRepository.existsById(2L)).thenReturn(false);

        Szoba result = szobaService.updateSzoba(2L, szoba);

        assertTrue(result == null);
        verify(szobaRepository, never()).save(szoba);
    }

    @Test
    void deleteSzobaReturnsFalseWhenMissing() {
        when(szobaRepository.existsById(99L)).thenReturn(false);

        boolean result = szobaService.deleteSzoba(99L);

        assertFalse(result);
        verify(szobaRepository, never()).deleteById(99L);
    }
}
