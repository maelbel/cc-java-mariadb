package com.dawan.medical_api.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.dawan.medical_api.entity.Consultation;
import java.time.LocalDate;


public interface ConsultationRepository extends GenericRepository<Consultation, Long> {
    
    List<Consultation> findByDateContaining(LocalDate date, Pageable pageable);
    
    List<Consultation> findByPatientNss(String patientNss, Pageable pageable);
  
}
