package com.hotel.service;

import com.hotel.entity.Vendeg;
import com.hotel.repository.VendegRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VendegServiceTest {

    @Mock
    private VendegRepository vendegRepository;

    @InjectMocks
    private VendegService vendegService;

    private Vendeg vendeg;

    @BeforeEach
    void setUp() {
        vendeg = new Vendeg();
        vendeg.setId(1L);
        vendeg.setNev("Teszt Elek");
        vendeg.setEmail("teszt@example.com");
        vendeg.setTelefon("06301234567");
        vendeg.setCim("Budapest");
    }

    @Test
    void getAllVendegReturnsRepositoryData() {
        when(vendegRepository.findAll()).thenReturn(List.of(vendeg));

        List<Vendeg> result = vendegService.getAllVendeg();

        assertNotNull(result);
        assertTrue(result.size() == 1);
    }

    @Test
    void updateVendegReturnsSavedGuestWhenExists() {
        Vendeg ujVendeg = new Vendeg();
        ujVendeg.setNev("Masik Elek");
        ujVendeg.setEmail("masik@example.com");
        ujVendeg.setTelefon("06201234567");
        ujVendeg.setCim("Szeged");

        when(vendegRepository.existsById(1L)).thenReturn(true);
        when(vendegRepository.save(ujVendeg)).thenReturn(ujVendeg);

        Vendeg result = vendegService.updateVendeg(1L, ujVendeg);

        assertSame(ujVendeg, result);
        verify(vendegRepository).save(ujVendeg);
    }

    @Test
    void deleteVendegReturnsFalseWhenMissing() {
        when(vendegRepository.existsById(8L)).thenReturn(false);

        boolean result = vendegService.deleteVendeg(8L);

        assertFalse(result);
        verify(vendegRepository, never()).deleteById(8L);
    }

    @Test
    void getVendegByEmailReturnsRepositoryResult() {
        when(vendegRepository.findByEmail("teszt@example.com")).thenReturn(vendeg);

        Vendeg result = vendegService.getVendegByEmail("teszt@example.com");

        assertSame(vendeg, result);
        assertTrue(result.getEmail().contains("@"));
    }
}
