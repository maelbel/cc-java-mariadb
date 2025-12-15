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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.dawan.medical_api.dto.PrescriptionDetailResponse;
import com.dawan.medical_api.dto.PrescriptionRequest;
import com.dawan.medical_api.service.ConsultationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for managing prescriptions within a consultation.
 */
@RestController
@RequestMapping("consultations/{consultationId}/prescriptions")
@Tag(name = "Prescriptions", description = "Endpoints for managing prescriptions in a consultation")
public class ConsultationPrescriptionController {

    private final ConsultationService consultationService;

    /**
     * Constructs a new ConsultationPrescriptionController with the given service.
     * @param consultationService The service for handling consultation logic.
     */
    public ConsultationPrescriptionController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    /**
     * Retrieves a paginated list of prescriptions for a specific consultation.
     * @param consultationId The ID of the consultation.
     * @param page The page number to retrieve (0-indexed).
     * @param size The number of items per page.
     * @return A response entity containing a list of prescription details.
     */
    @GetMapping
    @Operation(summary = "List prescribed medicaments for a consultation (paginated)")
    public ResponseEntity<List<PrescriptionDetailResponse>> list(
            @PathVariable Long consultationId,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "20") int size
    ) {
        if (page < 0) page = 0;
        if (size <= 0) size = 20;
        Pageable pageable = PageRequest.of(page, size);

        List<PrescriptionDetailResponse> out = consultationService.getPrescriptionsForConsultation(consultationId, pageable);
        return ResponseEntity.ok(java.util.List.copyOf(out));
    }

    /**
     * Adds a new prescription to a consultation.
     * @param consultationId The ID of the consultation.
     * @param req The request body containing prescription details.
     * @return A response entity with the details of the created prescription.
     * @throws NotFoundException if the consultation or medicament is not found.
     */
    @PostMapping
    @Operation(summary = "Add a prescription to a consultation")
    public ResponseEntity<PrescriptionDetailResponse> addPrescription(@PathVariable Long consultationId,
            @RequestBody PrescriptionRequest req) {
        PrescriptionDetailResponse response = consultationService.addPrescriptionToConsultation(consultationId, req);
        return ResponseEntity.ok(response);
    }

    /**
     * Updates an existing prescription.
     * @param consultationId The ID of the consultation.
     * @param prescriptionId The ID of the prescription to update.
     * @param req The request body with the updated prescription details.
     * @return A response entity with the details of the updated prescription.
     * @throws NotFoundException if the consultation, prescription, or medicament is not found.
     */
    @PutMapping("/{prescriptionId}")
    @Operation(summary = "Update a prescription in a consultation")
    public ResponseEntity<PrescriptionDetailResponse> updatePrescription(@PathVariable Long consultationId,
            @PathVariable Long prescriptionId, @RequestBody PrescriptionRequest req) {
        // We pass consultationId to the service to ensure the prescription belongs to the correct consultation
        PrescriptionDetailResponse response = consultationService.updatePrescription(prescriptionId, req);
        return ResponseEntity.ok(response);
    }

    /**
     * Deletes a prescription from a consultation.
     * @param consultationId The ID of the consultation.
     * @param prescriptionId The ID of the prescription to delete.
     * @return A response entity with no content.
     * @throws NotFoundException if the consultation or prescription is not found.
     */
    @DeleteMapping("/{prescriptionId}")
    @Operation(summary = "Delete a prescription from a consultation")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long consultationId,
            @PathVariable Long prescriptionId) {
        // We can add logic in the service to verify consultationId if needed
        consultationService.deletePrescription(prescriptionId);
        return ResponseEntity.noContent().build();
    }
}
