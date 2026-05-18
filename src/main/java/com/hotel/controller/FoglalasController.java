package com.hotel.controller;

import com.hotel.entity.Foglalas;
import com.hotel.service.FoglalasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/foglalas")
public class FoglalasController {

    private final FoglalasService foglalasService;

    @Autowired
    public FoglalasController(FoglalasService foglalasService) {
        this.foglalasService = foglalasService;
    }

    @GetMapping
    public ResponseEntity<List<Foglalas>> getAllFoglalas() {
        List<Foglalas> foglalasok = foglalasService.getAllFoglalas();
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Foglalas> getFoglalasById(@PathVariable Long id) {
        Optional<Foglalas> foglalas = foglalasService.getFoglalasById(id);
        return foglalas.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Foglalas> createFoglalas(@RequestBody Foglalas foglalas) {
        Foglalas createdFoglalas = foglalasService.createFoglalas(foglalas);
        return ResponseEntity.ok(createdFoglalas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Foglalas> updateFoglalas(@PathVariable Long id, @RequestBody Foglalas foglalas) {
        Foglalas updatedFoglalas = foglalasService.updateFoglalas(id, foglalas);
        if (updatedFoglalas != null) {
            return ResponseEntity.ok(updatedFoglalas);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoglalas(@PathVariable Long id) {
        if (foglalasService.deleteFoglalas(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/vendeg/{vendegId}")
    public ResponseEntity<List<Foglalas>> getFoglalasbyVendegId(@PathVariable Long vendegId) {
        List<Foglalas> foglalasok = foglalasService.getFoglalasbyVendegId(vendegId);
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/szoba/{szobaId}")
    public ResponseEntity<List<Foglalas>> getFoglalasbyVendegIdBySzobaId(@PathVariable Long szobaId) {
        List<Foglalas> foglalasok = foglalasService.getFoglalasbyVendegIdBySzobaId(szobaId);
        return ResponseEntity.ok(foglalasok);
    }

    @GetMapping("/statusz/{statusz}")
    public ResponseEntity<List<Foglalas>> getFoglalasbyStatusz(@PathVariable String statusz) {
        List<Foglalas> foglalasok = foglalasService.getFoglalasbyStatusz(statusz);
        return ResponseEntity.ok(foglalasok);
    }
}

