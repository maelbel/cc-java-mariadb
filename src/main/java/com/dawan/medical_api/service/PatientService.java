package com.dawan.medical_api.service;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dawan.medical_api.entity.Patient;
import com.dawan.medical_api.exception.NotFoundException;
import com.dawan.medical_api.repository.PatientRepository;

import jakarta.transaction.Transactional;

/**
 * Service layer for managing patients.
 */
@Service
@Transactional
public class PatientService {

    private static final String PATIENT_NOT_FOUND = "Patient not found with id: ";
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /**
     * Retrieves a paginated list of all patients.
     * @param pageable The pagination information.
     * @return A list of patients.
     */
    public List<Patient> getAllPatients(Pageable pageable) {
        if (pageable == null) {
            return patientRepository.findAll();
        }
        var page = patientRepository.findAll(pageable);
        return page.getContent();
    }

    /**
     * Retrieves all patients without pagination.
     * This overload is provided for simple list endpoints and tests that
     * expect a plain list result.
     * @return A list of all patients.
     */
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    /**
     * Retrieves a patient by their ID.
     * @param id The ID of the patient.
     * @return The patient.
     * @throws NotFoundException if the patient is not found.
     */
    public Patient getPatientById(String id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(PATIENT_NOT_FOUND + id));
    }

    /**
     * Creates a new patient.
     * @param patient The patient to create.
     * @return The created patient.
     */
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    /**
     * Updates an existing patient.
     * @param id The ID of the patient to update.
     * @param patientDetails The updated patient details.
     * @return The updated patient.
     * @throws NotFoundException if the patient is not found.
     */
    public Patient updatePatient(String id, Patient patientDetails) {
        Patient patient = getPatientById(id);
        patient.setNss(patientDetails.getNss());
        patient.setNomPAT(patientDetails.getNomPAT());
        return patientRepository.save(patient);
    }

    /**
     * Deletes a patient by their ID.
     * @param id The ID of the patient to delete.
     * @throws NotFoundException if the patient is not found.
     */
    public void deletePatient(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(PATIENT_NOT_FOUND + id));
        patientRepository.delete(patient);
    }

    /**
     * Searches for patients by a given term.
     * @param term The search term.
     * @param pageable The pagination information.
     * @return A list of matching patients.
     */
    public List<Patient> searchPatients(String term, Pageable pageable) {
        List<Patient> results = patientRepository.findByNss(term, pageable);
        if (results == null || results.isEmpty()) {
            results = patientRepository.findByNomPATContaining(term, pageable);
        }
        return results;
    }
}
