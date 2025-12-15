package com.dawan.medical_api.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.dawan.medical_api.entity.Patient;

public interface PatientRepository extends GenericRepository<Patient, String> {
    
    List<Patient> findByNomPATContaining(String nomPAT, Pageable pageable);
    
    List<Patient> findByNss(String nss, Pageable pageable);

}
