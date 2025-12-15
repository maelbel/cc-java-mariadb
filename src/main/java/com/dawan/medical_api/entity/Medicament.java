package com.dawan.medical_api.entity;

import java.io.Serializable;
import java.util.List;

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
 * Medicament entity representing a medication.
 */
@Entity
@Table(name = "medicaments")
public class Medicament implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * The code of the medicament.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long code;

    /**
     * The label of the medicament.
     */
    private String libelle;

    /**
     * The list of prescriptions associated with the medicament.
     */
    @OneToMany(mappedBy = "medicament")
    private List<Prescription> prescriptions;
}
