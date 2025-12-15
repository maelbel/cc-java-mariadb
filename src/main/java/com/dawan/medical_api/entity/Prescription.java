package com.dawan.medical_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

/**
 * Prescription entity representing a medical prescription.
 */
@Entity
@Table(name = "prescriptions")
public class Prescription implements Serializable {
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  /**
   * The consultation associated with the prescription.
   */
  @ManyToOne
  @JoinColumn(name = "consultation_id", nullable = false)
  @JsonIgnore
  private Consultation consultation;

  /**
   * The medicament associated with the prescription.
   */

  @ManyToOne
  @JoinColumn(name = "medicament_id", nullable = false)
  private Medicament medicament;

  /**
   * The number of times the medicament should be taken.
   */
  private int nbPrises;
}
