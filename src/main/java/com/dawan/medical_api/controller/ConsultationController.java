package com.dawan.medical_api.controller;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dawan.medical_api.entity.Consultation;
import com.dawan.medical_api.service.ConsultationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for managing consultations for a specific patient.
 */
@RestController
@RequestMapping("patients/{patientId}/consultations")
@Tag(name = "Consultations", description = "Endpoints for managing patient consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    /**
     * Constructs a new ConsultationController with the given service.
     * @param consultationService The service for consultation data.
     */
    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    /**
     * Retrieves a paginated list of consultations for a specific patient.
     * @param patientId The ID of the patient.
     * @param page The page number to retrieve (0-indexed).
     * @param size The number of items per page.
     * @return A response entity containing the list of consultations.
     */
    @GetMapping
    @Operation(summary = "List consultations for a patient with pagination")
        public ResponseEntity<List<Consultation>> listForPatient(
            @PathVariable String patientId,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "20") int size
    ) {
        if (page < 0) page = 0;
        if (size <= 0) size = 20;
        Pageable pageable = PageRequest.of(page, size);

        List<Consultation> results = consultationService.getConsultationsForPatient(patientId, pageable);
        return ResponseEntity.ok(results);
    }
}
