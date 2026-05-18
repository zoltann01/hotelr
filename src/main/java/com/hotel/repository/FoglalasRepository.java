package com.hotel.repository;

import com.hotel.entity.Foglalas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FoglalasRepository extends JpaRepository<Foglalas, Long> {
    
    List<Foglalas> findByVendegId(Long vendegId);
    
    List<Foglalas> findBySzobaId(Long szobaId);
    
    List<Foglalas> findByStatusz(String statusz);
    
    List<Foglalas> findByBejelentkezesidejeAfterAndKijelentkezesidejeBeforeAndSzobaId(
            LocalDate kezdes, LocalDate veg, Long szobaId);
}

