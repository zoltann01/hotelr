package com.hotel.service;

import com.hotel.entity.Foglalas;
import com.hotel.repository.FoglalasRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FoglalasService {

    private final FoglalasRepository foglalasRepository;

    public FoglalasService(FoglalasRepository foglalasRepository) {
        this.foglalasRepository = foglalasRepository;
    }

    public List<Foglalas> getAllFoglalas() {
        return foglalasRepository.findAll();
    }

    public Optional<Foglalas> getFoglalasById(Long id) {
        return foglalasRepository.findById(id);
    }

    public Foglalas createFoglalas(Foglalas foglalas) {
        return foglalasRepository.save(foglalas);
    }

    public Foglalas updateFoglalas(Long id, Foglalas foglalas) {
        if (foglalasRepository.existsById(id)) {
            foglalas.setId(id);
            return foglalasRepository.save(foglalas);
        }
        return null;
    }

    public boolean deleteFoglalas(Long id) {
        if (foglalasRepository.existsById(id)) {
            foglalasRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Foglalas> getFoglalasbyVendegId(Long vendegId) {
        return foglalasRepository.findByVendegId(vendegId);
    }

    public List<Foglalas> getFoglalasbyVendegIdBySzobaId(Long szobaId) {
        return foglalasRepository.findBySzobaId(szobaId);
    }

    public List<Foglalas> getFoglalasbyStatusz(String statusz) {
        return foglalasRepository.findByStatusz(statusz);
    }

    public List<Foglalas> getAvailableSzobaForDateRange(LocalDate kezdes, LocalDate veg, Long szobaId) {
        return foglalasRepository.findByBejelentkezesidejeAfterAndKijelentkezesidejeBeforeAndSzobaId(kezdes, veg, szobaId);
    }
}

