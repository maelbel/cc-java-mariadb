package com.dawan.medical_api.dto;

public class PrescriptionRequest {
    private Long medicamentId;
    private int nbPrises;

    public PrescriptionRequest() {
        // Default constructor for DTO serialization/deserialization
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }

    public int getNbPrises() {
        return nbPrises;
    }

    public void setNbPrises(int nbPrises) {
        this.nbPrises = nbPrises;
    }
}
