package com.dawan.medical_api.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dawan.medical_api.entity.Prescription;

public interface PrescriptionRepository extends GenericRepository<Prescription, Long> {
    
    List<Prescription> findByNbPrisesContaining(int nbPrises, Pageable pageable);
    
    List<Prescription> findByConsultationNumero(Long consultationNumero, Pageable pageable);

    @Query("select p from Prescription p where p.consultation.numero = :numero")
    List<Prescription> findByConsultationId(@Param("numero") Long consultationId, Pageable pageable);
  
}
