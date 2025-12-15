package com.dawan.medical_api.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
 * Consultation entity representing a medical consultation.
 */
@Entity
@Table(name = "consultations")
public class Consultation implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long numero;

    /**
     * The date of the consultation.
     */  
    private LocalDate date;

    /**
     * The medical professional who conducted the consultation.
     */
    @ManyToOne
    private Medecin medecin;

    /**
     * The patient who attended the consultation.
     */
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    /**
     * The list of prescriptions associated with the consultation.
     */
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Prescription> prescriptions;
    
    /**
     * The path to the document associated to the consultation.
     * This could be a path to a file or a URL.
     */
    private String documentPath;
}
