package com.dawan.medical_api.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.dawan.medical_api.entity.Medicament;

public interface MedicamentRepository extends GenericRepository<Medicament, Long> {
    
    List<Medicament> findByLibelleContaining(String libelle, Pageable pageable);
  
}
