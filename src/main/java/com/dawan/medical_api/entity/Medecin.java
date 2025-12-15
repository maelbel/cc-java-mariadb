package com.dawan.medical_api.entity;

import java.io.Serializable;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
 * Represents a medical professional (doctor).
 */
@Entity
@Table(name = "medecins")
public class Medecin implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * The doctor's registration number.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long matricule;
    
    /**
     * The name of the doctor.
     */
    private String nomMED;

    /**
     * The list of consultations provided by this doctor.
     */
    @OneToMany(mappedBy = "medecin")
    @JsonIgnore
    private List<Consultation> consultations;
}
