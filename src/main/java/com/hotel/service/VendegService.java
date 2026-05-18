package com.hotel.service;

import com.hotel.entity.Vendeg;
import com.hotel.repository.VendegRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VendegService {

    private final VendegRepository vendegRepository;

    public VendegService(VendegRepository vendegRepository) {
        this.vendegRepository = vendegRepository;
    }

    public List<Vendeg> getAllVendeg() {
        return vendegRepository.findAll();
    }

    public Optional<Vendeg> getVendegById(Long id) {
        return vendegRepository.findById(id);
    }

    public Vendeg createVendeg(Vendeg vendeg) {
        return vendegRepository.save(vendeg);
    }

    public Vendeg updateVendeg(Long id, Vendeg vendeg) {
        if (vendegRepository.existsById(id)) {
            vendeg.setId(id);
            return vendegRepository.save(vendeg);
        }
        return null;
    }

    public boolean deleteVendeg(Long id) {
        if (vendegRepository.existsById(id)) {
            vendegRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Vendeg getVendegByEmail(String email) {
        return vendegRepository.findByEmail(email);
    }
}
