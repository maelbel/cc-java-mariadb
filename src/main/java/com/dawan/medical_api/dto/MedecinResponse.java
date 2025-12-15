package com.dawan.medical_api.dto;

public class MedecinResponse {
    private Long matricule;
    private String nomMED;

    public MedecinResponse() {}

    public MedecinResponse(Long matricule, String nomMED) {
        this.matricule = matricule;
        this.nomMED = nomMED;
    }

    public Long getMatricule() { return matricule; }
    public void setMatricule(Long matricule) { this.matricule = matricule; }
    public String getNomMED() { return nomMED; }
    public void setNomMED(String nomMED) { this.nomMED = nomMED; }
}
