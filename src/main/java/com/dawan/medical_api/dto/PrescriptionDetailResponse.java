package com.dawan.medical_api.dto;

public class PrescriptionDetailResponse {
    private Long prescriptionId;
    private Long medicamentId;
    private String medicamentCode;
    private String medicamentLibelle;
    private int nbPrises;

    public PrescriptionDetailResponse() {}

    public PrescriptionDetailResponse(Long prescriptionId, Long medicamentId, String medicamentCode, String medicamentLibelle, int nbPrises) {
        this.prescriptionId = prescriptionId;
        this.medicamentId = medicamentId;
        this.medicamentCode = medicamentCode;
        this.medicamentLibelle = medicamentLibelle;
        this.nbPrises = nbPrises;
    }

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }

    public String getMedicamentCode() {
        return medicamentCode;
    }

    public void setMedicamentCode(String medicamentCode) {
        this.medicamentCode = medicamentCode;
    }

    public String getMedicamentLibelle() {
        return medicamentLibelle;
    }

    public void setMedicamentLibelle(String medicamentLibelle) {
        this.medicamentLibelle = medicamentLibelle;
    }

    public int getNbPrises() {
        return nbPrises;
    }

    public void setNbPrises(int nbPrises) {
        this.nbPrises = nbPrises;
    }
}
