package com.hotel.repository;

import com.hotel.entity.Szoba;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SzobaRepository extends JpaRepository<Szoba, Long> {
    
    Szoba findBySzobaszam(String szobaszam);
}
