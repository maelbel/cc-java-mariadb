package com.dawan.medical_api.entity;

import java.io.Serializable;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

/**
 * Represents a patient.
 */
@Entity
@Table(name = "patients")
public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * The patient's social security number.
     */
    @Id
    @Column(nullable = false, unique = true)
    private String nss;
    
    /**
     * The name of the patient.
     */
    private String nomPAT;

    /**
     * The list of consultations for this patient.
     */
    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private List<Consultation> consultations;
}
