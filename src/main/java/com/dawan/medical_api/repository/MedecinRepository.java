package com.dawan.medical_api.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.dawan.medical_api.entity.Medecin;

public interface MedecinRepository extends GenericRepository<Medecin, Long> {
    
    List<Medecin> findByNomMEDContaining(String nomMED, Pageable pageable);
    
    List<Medecin> findByMatricule(Long matricule, Pageable pageable);
  
}
