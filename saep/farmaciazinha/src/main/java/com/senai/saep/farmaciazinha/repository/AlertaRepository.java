package com.senai.saep.farmaciazinha.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.saep.farmaciazinha.models.Alerta;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Integer>{
    
}
