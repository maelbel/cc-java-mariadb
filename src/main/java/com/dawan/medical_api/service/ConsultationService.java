package com.dawan.medical_api.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dawan.medical_api.dto.ConsultationRequest;
import com.dawan.medical_api.dto.ConsultationResponse;
import com.dawan.medical_api.dto.PrescriptionDetailResponse;
import com.dawan.medical_api.dto.PrescriptionRequest;
import com.dawan.medical_api.entity.Consultation;
import com.dawan.medical_api.entity.Medecin;
import com.dawan.medical_api.entity.Patient;
import com.dawan.medical_api.entity.Prescription;
import com.dawan.medical_api.exception.NotFoundException;
import com.dawan.medical_api.repository.ConsultationRepository;
import com.dawan.medical_api.repository.MedecinRepository;
import com.dawan.medical_api.repository.MedicamentRepository;
import com.dawan.medical_api.repository.PatientRepository;
import com.dawan.medical_api.repository.PrescriptionRepository;

import jakarta.transaction.Transactional;

/**
 * Service for managing consultations.
 * This service encapsulates the business logic for creating, updating, and managing consultations.
 */
@Service
@Transactional
public class ConsultationService {

    private static final String CONSULTATION_NOT_FOUND = "Consultation not found with id: ";
    private static final String PATIENT_NOT_FOUND = "Patient not found with id: ";
    private static final String MEDECIN_NOT_FOUND = "Medecin not found with id: ";
    private static final String PRESCRIPTION_NOT_FOUND = "Prescription not found: ";
    private static final String MEDICAMENT_NOT_FOUND = "Medicament not found: ";

    private final ConsultationRepository consultationRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;
    private final FileStorageService fileStorageService;
    private final PrescriptionRepository prescriptionRepository;
    private final MedicamentRepository medicamentRepository;


    /**
     * Constructs a new ConsultationService.
     * @param consultationRepository The repository for consultation data.
     * @param patientRepository The repository for patient data.
     * @param medecinRepository The repository for medecin data.
     * @param fileStorageService The service for file storage and retrieval.
     */
    public ConsultationService(ConsultationRepository consultationRepository, PatientRepository patientRepository,
            MedecinRepository medecinRepository, FileStorageService fileStorageService,
            PrescriptionRepository prescriptionRepository, MedicamentRepository medicamentRepository) {
        this.consultationRepository = consultationRepository;
        this.patientRepository = patientRepository;
        this.medecinRepository = medecinRepository;
        this.fileStorageService = fileStorageService;
        this.prescriptionRepository = prescriptionRepository;
        this.medicamentRepository = medicamentRepository;
    }

    /**
     * Schedules a new consultation.
     * @param req The request containing consultation details.
     * @return The created consultation details.
     * @throws IllegalArgumentException if the date is not in the future.
     * @throws NotFoundException if the patient or medecin is not found.
     */
    public ConsultationResponse scheduleConsultation(ConsultationRequest req) {
        LocalDate date = req.getDate();
        if (date == null || !date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Consultation date must be in the future.");
        }

        Patient patient = patientRepository.findById(req.getPatientId())
                .orElseThrow(() -> new NotFoundException(PATIENT_NOT_FOUND + req.getPatientId()));

        Medecin medecin = medecinRepository.findById(req.getMedecinId())
                .orElseThrow(() -> new NotFoundException(MEDECIN_NOT_FOUND + req.getMedecinId()));

        Consultation consultation = new Consultation();
        consultation.setDate(date);
        consultation.setPatient(patient);
        consultation.setMedecin(medecin);
        consultation.setDocumentPath(req.getDocumentPath());

        Consultation saved = consultationRepository.save(consultation);
        
        return new ConsultationResponse(saved.getNumero(), saved.getDate(),
            saved.getMedecin() != null ? saved.getMedecin().getMatricule() : null,
            saved.getPatient() != null ? saved.getPatient().getNss() : null,
            saved.getDocumentPath());
    }

    /**
     * Updates an existing consultation.
     * @param id The ID of the consultation to update.
     * @param req The request containing the updated details.
     * @return The updated consultation details.
     * @throws IllegalArgumentException if the date is not in the future.
     * @throws NotFoundException if the consultation, patient, or medecin is not found.
     */
    public ConsultationResponse updateConsultation(Long id, ConsultationRequest req) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(CONSULTATION_NOT_FOUND + id));

        LocalDate date = req.getDate();
        if (date == null || !date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Consultation date must be in the future.");
        }

        Patient patient = patientRepository.findById(req.getPatientId())
                .orElseThrow(() -> new NotFoundException(PATIENT_NOT_FOUND + req.getPatientId()));

        Medecin medecin = medecinRepository.findById(req.getMedecinId())
                .orElseThrow(() -> new NotFoundException(MEDECIN_NOT_FOUND + req.getMedecinId()));

        consultation.setDate(date);
        consultation.setPatient(patient);
        consultation.setMedecin(medecin);
        consultation.setDocumentPath(req.getDocumentPath());

        Consultation saved = consultationRepository.save(consultation);

        return new ConsultationResponse(saved.getNumero(), saved.getDate(),
            saved.getMedecin() != null ? saved.getMedecin().getMatricule() : null,
            saved.getPatient() != null ? saved.getPatient().getNss() : null,
            saved.getDocumentPath());
    }

    /**
     * Deletes a consultation by its ID.
     * @param id The ID of the consultation to delete.
     * @throws NotFoundException if the consultation is not found.
     */
    public void deleteConsultation(Long id) {
        if (!consultationRepository.existsById(id)) {
            throw new NotFoundException(CONSULTATION_NOT_FOUND + id);
        }
        consultationRepository.deleteById(id);
    }

    /**
     * Retrieves a paginated list of consultations for a specific patient.
     * @param patientId The ID of the patient.
     * @param pageable The pagination information.
     * @return A list of consultations.
     */
    public List<Consultation> getConsultationsForPatient(String patientId, Pageable pageable) {
        return consultationRepository.findByPatientNss(patientId, pageable);
    }

    /**
     * Attaches a document to a consultation.
     * @param consultationId The ID of the consultation.
     * @param file The document file.
     * @return The relative path of the stored file.
     * @throws IOException if an I/O error occurs.
     * @throws NotFoundException if the consultation is not found.
     */
    public String attachDocumentToConsultation(Long consultationId, MultipartFile file) throws IOException {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new NotFoundException(CONSULTATION_NOT_FOUND + consultationId));

        String filename = file.getOriginalFilename();
        Path rel = Path.of("consultations", String.valueOf(consultationId), filename == null ? "" : filename);
        String relativePath = rel.toString().replace(java.io.File.separatorChar, '/');
        consultation.setDocumentPath(relativePath);
        consultationRepository.save(consultation);

        return relativePath;
    }

    /**
     * Loads the document for a given consultation as a resource.
     * @param consultationId The ID of the consultation.
     * @return The document as a Resource.
     * @throws MalformedURLException if the path is invalid.
     * @throws NotFoundException if the consultation or document is not found.
     */
    public Resource getConsultationDocumentAsResource(Long consultationId) throws MalformedURLException {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new NotFoundException(CONSULTATION_NOT_FOUND + consultationId));

        if (consultation.getDocumentPath() == null) {
            throw new NotFoundException("No document attached to consultation: " + consultationId);
        }

        java.util.Optional<Resource> resourceOpt = fileStorageService.loadAsResource(consultation.getDocumentPath());
        return resourceOpt.orElseThrow(() -> new NotFoundException("Stored resource not found for consultation: " + consultationId));
    }

    /**
     * Retrieves a paginated list of prescriptions for a specific consultation.
     * @param consultationId The ID of the consultation.
     * @param pageable The pagination information.
     * @return A list of prescription details.
     */
    public List<PrescriptionDetailResponse> getPrescriptionsForConsultation(Long consultationId, Pageable pageable) {
        List<Prescription> prescriptions = prescriptionRepository.findByConsultationNumero(consultationId, pageable);
        return prescriptions.stream().map(p -> {
            var m = p.getMedicament();
            return new PrescriptionDetailResponse(p.getId(), m != null ? m.getCode() : null,
                m != null ? String.valueOf(m.getCode()) : null,
                m != null ? m.getLibelle() : null,
                p.getNbPrises());
        }).toList();
    }

    /**
     * Adds a new prescription to a consultation.
     * @param consultationId The ID of the consultation.
     * @param req The request containing prescription details.
     * @return The details of the created prescription.
     * @throws NotFoundException if the consultation or medicament is not found.
     */
    public PrescriptionDetailResponse addPrescriptionToConsultation(Long consultationId, PrescriptionRequest req) {
        var consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new NotFoundException(CONSULTATION_NOT_FOUND + consultationId));
        var medicament = medicamentRepository.findById(req.getMedicamentId())
                .orElseThrow(() -> new NotFoundException(MEDICAMENT_NOT_FOUND + req.getMedicamentId()));

        Prescription prescription = new Prescription();
        prescription.setConsultation(consultation);
        prescription.setMedicament(medicament);
        prescription.setNbPrises(req.getNbPrises());

        Prescription saved = prescriptionRepository.save(prescription);
        var m = saved.getMedicament();
        return new PrescriptionDetailResponse(saved.getId(), m != null ? m.getCode() : null,
            m != null ? String.valueOf(m.getCode()) : null,
            m != null ? m.getLibelle() : null,
            saved.getNbPrises());
    }

    /**
     * Updates an existing prescription.
     * @param prescriptionId The ID of the prescription to update.
     * @param req The request containing the updated details.
     * @return The updated prescription details.
     * @throws NotFoundException if the prescription or medicament is not found.
     */
    public PrescriptionDetailResponse updatePrescription(Long prescriptionId, PrescriptionRequest req) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new NotFoundException(PRESCRIPTION_NOT_FOUND + prescriptionId));
        var medicament = medicamentRepository.findById(req.getMedicamentId())
                .orElseThrow(() -> new NotFoundException(MEDICAMENT_NOT_FOUND + req.getMedicamentId()));

        prescription.setMedicament(medicament);
        prescription.setNbPrises(req.getNbPrises());

        Prescription saved = prescriptionRepository.save(prescription);
        var m = saved.getMedicament();
        return new PrescriptionDetailResponse(saved.getId(), m != null ? m.getCode() : null,
            m != null ? String.valueOf(m.getCode()) : null,
            m != null ? m.getLibelle() : null,
            saved.getNbPrises());
    }

    /**
     * Deletes a prescription by its ID.
     * @param prescriptionId The ID of the prescription to delete.
     * @throws NotFoundException if the prescription is not found.
     */
    public void deletePrescription(Long prescriptionId) {
        if (!prescriptionRepository.existsById(prescriptionId)) {
            throw new NotFoundException(PRESCRIPTION_NOT_FOUND + prescriptionId);
        }
        prescriptionRepository.deleteById(prescriptionId);
    }
}
