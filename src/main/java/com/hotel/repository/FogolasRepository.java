package com.hotel.repository;

import com.hotel.entity.Foglolas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FogolasRepository extends JpaRepository<Foglolas, Long> {
    
    List<Foglolas> findByVendegId(Long vendegId);
    
    List<Foglolas> findBySzobaId(Long szobaId);
    
    List<Foglolas> findByStatusz(String statusz);
    
    List<Foglolas> findByBejelentkezesidejeAfterAndKijelentkezesidejeBeforeAndSzobaId(
            LocalDate kezdes, LocalDate veg, Long szobaId);
}
