package com.hotel.controller;

import com.hotel.entity.Szoba;
import com.hotel.service.SzobaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/szoba")
public class SzobaController {

    @Autowired
    private SzobaService szobaService;

    @GetMapping
    public ResponseEntity<List<Szoba>> getAllSzoba() {
        List<Szoba> szobak = szobaService.getAllSzoba();
        return ResponseEntity.ok(szobak);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Szoba> getSzobaById(@PathVariable Long id) {
        Optional<Szoba> szoba = szobaService.getSzobaById(id);
        return szoba.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Szoba> createSzoba(@RequestBody Szoba szoba) {
        Szoba createdSzoba = szobaService.createSzoba(szoba);
        return ResponseEntity.ok(createdSzoba);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Szoba> updateSzoba(@PathVariable Long id, @RequestBody Szoba szoba) {
        Szoba updatedSzoba = szobaService.updateSzoba(id, szoba);
        if (updatedSzoba != null) {
            return ResponseEntity.ok(updatedSzoba);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSzoba(@PathVariable Long id) {
        if (szobaService.deleteSzoba(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/szobaszam/{szobaszam}")
    public ResponseEntity<Szoba> getSzobaBySzobaszam(@PathVariable String szobaszam) {
        Szoba szoba = szobaService.getSzobaBySzobaszam(szobaszam);
        if (szoba != null) {
            return ResponseEntity.ok(szoba);
        }
        return ResponseEntity.notFound().build();
    }
}
