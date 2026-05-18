package com.hotel.service;

import com.hotel.entity.Szoba;
import com.hotel.repository.SzobaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SzobaService {

    private final SzobaRepository szobaRepository;

    public SzobaService(SzobaRepository szobaRepository) {
        this.szobaRepository = szobaRepository;
    }

    public List<Szoba> getAllSzoba() {
        return szobaRepository.findAll();
    }

    public Optional<Szoba> getSzobaById(Long id) {
        return szobaRepository.findById(id);
    }

    public Szoba createSzoba(Szoba szoba) {
        return szobaRepository.save(szoba);
    }

    public Szoba updateSzoba(Long id, Szoba szoba) {
        if (szobaRepository.existsById(id)) {
            szoba.setId(id);
            return szobaRepository.save(szoba);
        }
        return null;
    }

    public boolean deleteSzoba(Long id) {
        if (szobaRepository.existsById(id)) {
            szobaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Szoba getSzobaBySzobaszam(String szobaszam) {
        return szobaRepository.findBySzobaszam(szobaszam);
    }
}
