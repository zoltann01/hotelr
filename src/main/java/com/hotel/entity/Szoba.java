package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "szoba")
@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
