package com.hotel.controller;

import com.hotel.entity.Vendeg;
import com.hotel.service.VendegService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vendeg")
public class VendegController {

    @Autowired
    private VendegService vendegService;

    @GetMapping
    public ResponseEntity<List<Vendeg>> getAllVendeg() {
        List<Vendeg> vendeglista = vendegService.getAllVendeg();
        return ResponseEntity.ok(vendeglista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vendeg> getVendegById(@PathVariable Long id) {
        Optional<Vendeg> vendeg = vendegService.getVendegById(id);
        return vendeg.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vendeg> createVendeg(@RequestBody Vendeg vendeg) {
        Vendeg createdVendeg = vendegService.createVendeg(vendeg);
        return ResponseEntity.ok(createdVendeg);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vendeg> updateVendeg(@PathVariable Long id, @RequestBody Vendeg vendeg) {
        Vendeg updatedVendeg = vendegService.updateVendeg(id, vendeg);
        if (updatedVendeg != null) {
            return ResponseEntity.ok(updatedVendeg);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVendeg(@PathVariable Long id) {
        if (vendegService.deleteVendeg(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Vendeg> getVendegByEmail(@PathVariable String email) {
        Vendeg vendeg = vendegService.getVendegByEmail(email);
        if (vendeg != null) {
            return ResponseEntity.ok(vendeg);
        }
        return ResponseEntity.notFound().build();
    }
}
