package com.dawan.medical_api.controller;

import java.io.IOException;
import java.net.MalformedURLException;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.dawan.medical_api.service.ConsultationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for managing documents associated with a consultation.
 */
@RestController
@RequestMapping("consultations/{consultationId}/document")
@Tag(name = "Consultation Documents", description = "Endpoints for uploading and downloading consultation documents")
public class ConsultationDocumentController {

    private final ConsultationService consultationService;

    /**
     * Constructs a new ConsultationDocumentController.
     * @param consultationService The service for handling consultation logic.
     */
    public ConsultationDocumentController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    /**
     * Uploads a document and attaches it to a specific consultation.
     * @param consultationId The ID of the consultation.
     * @param file The document file to upload.
     * @return A response entity containing the relative path of the stored file.
     * @throws IOException if an I/O error occurs during file storage.
     * @throws NotFoundException if the consultation is not found.
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload and attach a document to a consultation")
    public ResponseEntity<String> upload(@PathVariable Long consultationId,
            @RequestParam MultipartFile file) throws IOException {
        String relativePath = consultationService.attachDocumentToConsultation(consultationId, file);
        return ResponseEntity.ok(relativePath);
    }

    /**
     * Downloads the document attached to a specific consultation.
     * @param consultationId The ID of the consultation.
     * @return A response entity containing the document resource.
     * @throws MalformedURLException if the file path is invalid.
     * @throws NotFoundException if the consultation or its document is not found.
     */
    @GetMapping
    @Operation(summary = "Download the document attached to a consultation")
    public ResponseEntity<Resource> download(@PathVariable Long consultationId) throws MalformedURLException {
        Resource res = consultationService.getConsultationDocumentAsResource(consultationId);
        String contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + res.getFilename() + "\"")
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body(res);
    }
}
