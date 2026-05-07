package com.senai.saep.farmaciazinha.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.saep.farmaciazinha.models.Historico;

@Repository
public interface HistoricoRepository extends JpaRepository<Historico, Integer>{
    
}
