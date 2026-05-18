package com.hotel.repository;

import com.hotel.entity.Vendeg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendegRepository extends JpaRepository<Vendeg, Long> {
    
    Vendeg findByEmail(String email);
}
