package com.dawan.medical_api.dto;

public class PatientResponse {
    private String id;
    private String nss;
    private String nomPAT;

    public PatientResponse() {}

    public PatientResponse(String id, String nss, String nomPAT) {
        this.id = id;
        this.nss = nss;
        this.nomPAT = nomPAT;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNss() { return nss; }
    public void setNss(String nss) { this.nss = nss; }
    public String getNomPAT() { return nomPAT; }
    public void setNomPAT(String nomPAT) { this.nomPAT = nomPAT; }
}
