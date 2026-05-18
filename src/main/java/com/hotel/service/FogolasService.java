package com.hotel.service;

import com.hotel.entity.Foglolas;
import com.hotel.repository.FogolasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FogolasService {

    @Autowired
    private FogolasRepository fogolasRepository;

    public List<Foglolas> getAllFoglolas() {
        return fogolasRepository.findAll();
    }

    public Optional<Foglolas> getFoglolasById(Long id) {
        return fogolasRepository.findById(id);
    }

    public Foglolas createFoglolas(Foglolas foglolas) {
        return fogolasRepository.save(foglolas);
    }

    public Foglolas updateFoglolas(Long id, Foglolas foglolas) {
        if (fogolasRepository.existsById(id)) {
            foglolas.setId(id);
            return fogolasRepository.save(foglolas);
        }
        return null;
    }

    public boolean deleteFoglolas(Long id) {
        if (fogolasRepository.existsById(id)) {
            fogolasRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Foglolas> getFoglolasbyVendegId(Long vendegId) {
        return fogolasRepository.findByVendegId(vendegId);
    }

    public List<Foglolas> getFoglolasbyVendegIdBySzobaId(Long szobaId) {
        return fogolasRepository.findBySzobaId(szobaId);
    }

    public List<Foglolas> getFoglolasbyStatusz(String statusz) {
        return fogolasRepository.findByStatusz(statusz);
    }

    public List<Foglolas> getAvailableSzobaForDateRange(LocalDate kezdes, LocalDate veg, Long szobaId) {
        return fogolasRepository.findByBejelentkezesidejeAfterAndKijelentkezesidejeBeforeAndSzobaId(kezdes, veg, szobaId);
    }
}
