package com.hotel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "foglalas")
public class Foglalas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "szoba_id", nullable = false)
    private Szoba szoba;

    @ManyToOne
    @JoinColumn(name = "vendeg_id", nullable = false)
    private Vendeg vendeg;

    @Column(nullable = false)
    private LocalDate bejelentkezesideje;

    @Column(nullable = false)
    private LocalDate kijelentkezesideje;

    @Column(nullable = false)
    private String statusz;

    @Column(nullable = false)
    private Double osszesen;

    public Foglalas() {
    }

    public Foglalas(Long id, Szoba szoba, Vendeg vendeg, LocalDate bejelentkezesideje,
                    LocalDate kijelentkezesideje, String statusz, Double osszesen) {
        this.id = id;
        this.szoba = szoba;
        this.vendeg = vendeg;
        this.bejelentkezesideje = bejelentkezesideje;
        this.kijelentkezesideje = kijelentkezesideje;
        this.statusz = statusz;
        this.osszesen = osszesen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Szoba getSzoba() {
        return szoba;
    }

    public void setSzoba(Szoba szoba) {
        this.szoba = szoba;
    }

    public Vendeg getVendeg() {
        return vendeg;
    }

    public void setVendeg(Vendeg vendeg) {
        this.vendeg = vendeg;
    }

    public LocalDate getBejelentkezesideje() {
        return bejelentkezesideje;
    }

    public void setBejelentkezesideje(LocalDate bejelentkezesideje) {
        this.bejelentkezesideje = bejelentkezesideje;
    }

    public LocalDate getKijelentkezesideje() {
        return kijelentkezesideje;
    }

    public void setKijelentkezesideje(LocalDate kijelentkezesideje) {
        this.kijelentkezesideje = kijelentkezesideje;
    }

    public String getStatusz() {
        return statusz;
    }

    public void setStatusz(String statusz) {
        this.statusz = statusz;
    }

    public Double getOsszesen() {
        return osszesen;
    }

    public void setOsszesen(Double osszesen) {
        this.osszesen = osszesen;
    }
}

