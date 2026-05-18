package com.hotel.controller;

import com.hotel.entity.Foglolas;
import com.hotel.service.FogolasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/foglolas")
public class FogolasController {

    @Autowired
    private FogolasService fogolasService;

    @GetMapping
    public ResponseEntity<List<Foglolas>> getAllFoglolas() {
        List<Foglolas> foglalasok = fogolasService.getAllFoglolas();
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Foglolas> getFoglolasById(@PathVariable Long id) {
        Optional<Foglolas> foglolas = fogolasService.getFoglolasById(id);
        return foglolas.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Foglolas> createFoglolas(@RequestBody Foglolas foglolas) {
        Foglolas createdFoglolas = fogolasService.createFoglolas(foglolas);
        return ResponseEntity.ok(createdFoglolas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Foglolas> updateFoglolas(@PathVariable Long id, @RequestBody Foglolas foglolas) {
        Foglolas updatedFoglolas = fogolasService.updateFoglolas(id, foglolas);
        if (updatedFoglolas != null) {
            return ResponseEntity.ok(updatedFoglolas);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoglolas(@PathVariable Long id) {
        if (fogolasService.deleteFoglolas(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/vendeg/{vendegId}")
    public ResponseEntity<List<Foglolas>> getFoglolasbyVendegId(@PathVariable Long vendegId) {
        List<Foglolas> foglalasok = fogolasService.getFoglolasbyVendegId(vendegId);
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/szoba/{szobaId}")
    public ResponseEntity<List<Foglolas>> getFoglolasbyVendegIdBySzobaId(@PathVariable Long szobaId) {
        List<Foglolas> foglalasok = fogolasService.getFoglolasbyVendegIdBySzobaId(szobaId);
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/statusz/{statusz}")
    public ResponseEntity<List<Foglolas>> getFoglolasbyStatusz(@PathVariable String statusz) {
        List<Foglolas> foglalasok = fogolasService.getFoglolasbyStatusz(statusz);
        return ResponseEntity.ok(foglalasok);
    }
}
