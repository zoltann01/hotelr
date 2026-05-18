package com.hotel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "szoba")
public class Szoba {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String szobaszam;

    @Column(nullable = false)
    private String tippus;

    @Column(nullable = false)
    private Integer kapacitas;

    @Column(nullable = false)
    private Double ar;

    @Column(length = 500)
    private String leiras;

    public Szoba() {
    }

    public Szoba(Long id, String szobaszam, String tippus, Integer kapacitas, Double ar, String leiras) {
        this.id = id;
        this.szobaszam = szobaszam;
        this.tippus = tippus;
        this.kapacitas = kapacitas;
        this.ar = ar;
        this.leiras = leiras;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSzobaszam() {
        return szobaszam;
    }

    public void setSzobaszam(String szobaszam) {
        this.szobaszam = szobaszam;
    }

    public String getTippus() {
        return tippus;
    }

    public void setTippus(String tippus) {
        this.tippus = tippus;
    }

    public Integer getKapacitas() {
        return kapacitas;
    }

    public void setKapacitas(Integer kapacitas) {
        this.kapacitas = kapacitas;
    }

    public Double getAr() {
        return ar;
    }

    public void setAr(Double ar) {
        this.ar = ar;
    }

    public String getLeiras() {
        return leiras;
    }

    public void setLeiras(String leiras) {
        this.leiras = leiras;
    }
}
