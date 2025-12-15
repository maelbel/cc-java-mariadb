package com.dawan.medical_api.dto;

import java.time.LocalDate;

public class ConsultationResponse {
    private Long id;
    private LocalDate date;
    private Long medecinId;
    private String patientId;
    private String documentPath;

    public ConsultationResponse() {}

    public ConsultationResponse(Long id, LocalDate date, Long medecinId, String patientId, String documentPath) {
        this.id = id;
        this.date = date;
        this.medecinId = medecinId;
        this.patientId = patientId;
        this.documentPath = documentPath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
