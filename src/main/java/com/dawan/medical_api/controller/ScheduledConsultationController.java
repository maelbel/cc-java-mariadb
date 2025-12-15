package com.dawan.medical_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dawan.medical_api.dto.ConsultationRequest;
import com.dawan.medical_api.dto.ConsultationResponse;
import com.dawan.medical_api.service.ConsultationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for scheduling and managing consultations.
 */
@RestController
@RequestMapping("consultations")
@Tag(name = "Scheduled Consultations", description = "Endpoints for scheduling and managing consultations")
public class ScheduledConsultationController {

    private final ConsultationService consultationService;

    /**
     * Constructs a new ScheduledConsultationController.
     * @param consultationService The service for managing consultations.
     */
    public ScheduledConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    /**
     * Schedules a new consultation. The date must be in the future.
     * @param req The request body containing the consultation details.
     * @return A response entity with the details of the created consultation.
     */
    @PostMapping
    @Operation(summary = "Schedule a new consultation (must be future date)")
    public ResponseEntity<ConsultationResponse> create(@RequestBody ConsultationRequest req) {
        ConsultationResponse response = consultationService.scheduleConsultation(req);
        return ResponseEntity.ok(response);
    }

    /**
     * Updates a scheduled consultation. The date must be in the future.
     * @param id The ID of the consultation to update.
     * @param req The request body with the updated consultation details.
     * @return A response entity with the details of the updated consultation.
     * @throws NotFoundException if the consultation is not found.
     */
    @PutMapping("{id}")
    @Operation(summary = "Update a scheduled consultation (must be future date)")
    public ResponseEntity<ConsultationResponse> update(@PathVariable Long id, @RequestBody ConsultationRequest req) {
        ConsultationResponse response = consultationService.updateConsultation(id, req);
        return ResponseEntity.ok(response);
    }

    /**
     * Deletes a scheduled consultation.
     * @param id The ID of the consultation to delete.
     * @return A response entity with no content.
     * @throws NotFoundException if the consultation is not found.
     */
    @DeleteMapping("{id}")
    @Operation(summary = "Delete a scheduled consultation")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
        return ResponseEntity.noContent().build();
    }
}
