package com.dawan.medical_api.service;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dawan.medical_api.entity.Medecin;
import com.dawan.medical_api.exception.NotFoundException;
import com.dawan.medical_api.repository.MedecinRepository;

import jakarta.transaction.Transactional;

/**
 * Service layer for managing medecins.
 */
@Service
@Transactional
public class MedecinService {

    private static final String MEDECIN_NOT_FOUND = "Medecin not found with id: ";
    private final MedecinRepository medecinRepository;

    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    /**
     * Retrieves a paginated list of all medecins.
     * @param pageable The pagination information.
     * @return A list of medecins.
     */
    public List<Medecin> getAllMedecins(Pageable pageable) {
        if (pageable == null) {
            return medecinRepository.findAll();
        }
        var page = medecinRepository.findAll(pageable);
        return page.getContent();
    }

    /**
     * Retrieves all medecins without pagination.
     * @return A list of all medecins.
     */
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    /**
     * Retrieves a medecin by their ID.
     * @param id The ID of the medecin.
     * @return The medecin.
     * @throws NotFoundException if the medecin is not found.
     */
    public Medecin getMedecinById(Long id) {
        return medecinRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(MEDECIN_NOT_FOUND + id));
    }

    /**
     * Creates a new medecin.
     * @param medecin The medecin to create.
     * @return The created medecin.
     */
    public Medecin createMedecin(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    /**
     * Updates an existing medecin.
     * @param id The ID of the medecin to update.
     * @param medecinDetails The updated medecin details.
     * @return The updated medecin.
     * @throws NotFoundException if the medecin is not found.
     */
    public Medecin updateMedecin(Long id, Medecin medecinDetails) {
        Medecin medecin = getMedecinById(id);
        medecin.setMatricule(medecinDetails.getMatricule());
        medecin.setNomMED(medecinDetails.getNomMED());
        return medecinRepository.save(medecin);
    }

    /**
     * Deletes a medecin by their ID.
     * @param id The ID of the medecin to delete.
     * @throws NotFoundException if the medecin is not found.
     */
    public void deleteMedecin(Long id) {
        Medecin medecin = medecinRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(MEDECIN_NOT_FOUND + id));
        medecinRepository.delete(medecin);
    }

    /**
     * Searches for medecins by a given term.
     * @param term The search term.
     * @param pageable The pagination information.
     * @return A list of matching medecins.
     */
    public List<Medecin> searchMedecins(String term, Pageable pageable) {
        if (term == null || term.isBlank()) {
            return getAllMedecins(pageable);
        }

        try {
            Long matricule = Long.parseLong(term);

            List<Medecin> byMatricule = medecinRepository.findByMatricule(matricule, Pageable.unpaged());
            List<Medecin> byName = medecinRepository.findByNomMEDContaining(term, Pageable.unpaged());

            Map<Long, Medecin> merged = new LinkedHashMap<>();
            for (Medecin m : byMatricule) merged.put(m.getMatricule(), m);
            for (Medecin m : byName) merged.putIfAbsent(m.getMatricule(), m);

            List<Medecin> combined = new ArrayList<>(merged.values());

            if (pageable == null) return combined;

            int page = Math.max(0, pageable.getPageNumber());
            int size = Math.max(1, pageable.getPageSize());
            int from = page * size;
            if (from >= combined.size()) return Collections.emptyList();
            int to = Math.min(from + size, combined.size());
            return combined.subList(from, to);

        } catch (NumberFormatException ex) {
            return medecinRepository.findByNomMEDContaining(term, pageable);
        }
    }
}
