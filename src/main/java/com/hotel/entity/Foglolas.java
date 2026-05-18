package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "foglolas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Foglolas {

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
}
