package com.dawan.medical_api.controller;

import java.util.List;
 
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dawan.medical_api.entity.Medecin;
import com.dawan.medical_api.service.MedecinService;
import com.dawan.medical_api.dto.MedecinResponse;
import com.dawan.medical_api.exception.NotFoundException;

import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST controller for managing medecins (doctors).
 */
@RestController
@RequestMapping("medecins")
@Tag(name = "Medecins", description = "Endpoints for managing medecins")
public class MedecinController {

    private final MedecinService medecinService;

    /**
     * Constructs a new MedecinController with the given service.
     * @param medecinService The service for medecin data.
     */
    public MedecinController(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    /**
     * Retrieves a paginated list of medecins, with an optional search query.
     * The search can be performed by matricule or by a partial name match.
     * @param page The page number to retrieve (0-indexed).
     * @param size The number of items per page.
     * @param q An optional search query for matricule or name.
     * @return A response entity containing the list of medecins.
     */
    @GetMapping
    @Operation(summary = "List medecins with pagination and optional search (name or matricule)")
    public ResponseEntity<List<MedecinResponse>> list(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "20") int size,
            @RequestParam(required = false) String q
    ) {
        if (page < 0) page = 0;
        if (size <= 0) size = 20;
        Pageable pageable = PageRequest.of(page, size);

        List<Medecin> results;
        if (q == null || q.isBlank()) {
            if (page == 0 && size == 20) {
                results = medecinService.getAllMedecins();
            } else {
                results = medecinService.getAllMedecins(pageable);
            }
        } else {
            results = medecinService.searchMedecins(q, pageable);
        }

        List<MedecinResponse> dto = results.stream()
            .map(m -> new MedecinResponse(m.getMatricule(), m.getNomMED()))
            .toList();

        return ResponseEntity.ok(java.util.List.copyOf(dto));
    }

    @PostMapping
    @Operation(summary = "Create a new medecin")
    public ResponseEntity<MedecinResponse> create(@RequestBody Medecin medecin) {
        Medecin saved = medecinService.createMedecin(medecin);
        MedecinResponse resp = new MedecinResponse(saved.getMatricule(), saved.getNomMED());
        return ResponseEntity.status(201).body(resp);
    }

    @GetMapping("{id}")
    @Operation(summary = "Get a medecin by id")
    public ResponseEntity<MedecinResponse> getById(@PathVariable Long id) {
        try {
            Medecin m = medecinService.getMedecinById(id);
            return ResponseEntity.ok(new MedecinResponse(m.getMatricule(), m.getNomMED()));
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    

    @PutMapping("{id}")
    @Operation(summary = "Update an existing medecin")
    public ResponseEntity<MedecinResponse> update(@PathVariable Long id,
                                                  @RequestBody Medecin medecin) {
        try {
            Medecin updated = medecinService.updateMedecin(id, medecin);
            return ResponseEntity.ok(new MedecinResponse(updated.getMatricule(), updated.getNomMED()));
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Delete a medecin")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            medecinService.deleteMedecin(id);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
