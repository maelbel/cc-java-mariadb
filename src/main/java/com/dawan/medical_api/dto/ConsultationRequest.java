package com.dawan.medical_api.dto;

import java.time.LocalDate;

public class ConsultationRequest {
    private LocalDate date;
    private Long medecinId;
    private String patientId;
    private String documentPath;

    public ConsultationRequest() {
        // Default constructor required for JSON deserialization
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getMedecinId() {
        return medecinId;
    }

    public void setMedecinId(Long medecinId) {
        this.medecinId = medecinId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }
}
