package com.dawan.medical_api.controller;

import java.util.List;
 

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dawan.medical_api.entity.Patient;
import com.dawan.medical_api.service.PatientService;
import com.dawan.medical_api.dto.PatientResponse;
import com.dawan.medical_api.exception.NotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for managing patients.
 */
@RestController
@RequestMapping("patients")
@Tag(name = "Patients", description = "Endpoints for managing patients")
public class PatientController {

    private final PatientService patientService;

    /**
     * Constructs a new PatientController with the given service.
     * @param patientService The service for patient data.
     */
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    /**
     * Retrieves a paginated list of patients, with an optional search query.
     * The search query can match by exact NSS or by a partial name.
     * @param page The page number to retrieve (1-indexed).
     * @param size The number of items per page.
     * @param q An optional search query for NSS or name.
     * @return A response entity containing the list of patients.
     */
    @GetMapping
    @Operation(summary = "List patients with pagination and optional search (name or nss)")
    public ResponseEntity<List<PatientResponse>> list(
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "20") int size,
            @RequestParam(required = false) String q
    ) {
        if (page < 1) page = 1;
        if (size <= 0) size = 20;
        Pageable pageable = PageRequest.of(page - 1, size);

        List<Patient> results;
        if (q == null || q.isBlank()) {
            if (page == 1 && size == 20) {
                results = patientService.getAllPatients();
            } else {
                results = patientService.getAllPatients(pageable);
            }
        } else {
            results = patientService.searchPatients(q, pageable);
        }

        List<PatientResponse> dto = results.stream()
            .map(p -> new PatientResponse(p.getNss(), p.getNss(), p.getNomPAT()))
            .toList();

        return ResponseEntity.ok(java.util.List.copyOf(dto));
    }

    @PostMapping
    @Operation(summary = "Create a new patient")
    public ResponseEntity<PatientResponse> create(@RequestBody Patient patient) {
        Patient saved = patientService.createPatient(patient);
        PatientResponse resp = new PatientResponse(saved.getNss(), saved.getNss(), saved.getNomPAT());
        return ResponseEntity.status(201).body(resp);
    }

    @GetMapping("{id}")
    @Operation(summary = "Get a patient by id")
    public ResponseEntity<PatientResponse> getById(@PathVariable String id) {
        try {
            Patient p = patientService.getPatientById(id);
            return ResponseEntity.ok(new PatientResponse(p.getNss(), p.getNss(), p.getNomPAT()));
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("{id}")
    @Operation(summary = "Update an existing patient")
    public ResponseEntity<PatientResponse> update(@PathVariable String id,
                                                  @RequestBody Patient patient) {
        try {
            Patient updated = patientService.updatePatient(id, patient);
            return ResponseEntity.ok(new PatientResponse(updated.getNss(), updated.getNss(), updated.getNomPAT()));
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Delete a patient")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        try {
            patientService.deletePatient(id);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
