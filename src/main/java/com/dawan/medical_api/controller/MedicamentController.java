package com.dawan.medical_api.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dawan.medical_api.dto.MedicamentRequest;
import com.dawan.medical_api.dto.MedicamentResponse;
import com.dawan.medical_api.service.MedicamentService;

import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.Map;

@RestController
@RequestMapping("/medicaments")
@Tag(name = "Medicaments", description = "CRUD for medicaments")
public class MedicamentController {

    private final MedicamentService medicamentService;

    public MedicamentController(MedicamentService medicamentService) {
        this.medicamentService = medicamentService;
    }

    @PostMapping
    public ResponseEntity<MedicamentResponse> create(@RequestBody MedicamentRequest req) {
        MedicamentResponse res = medicamentService.create(req);
        return ResponseEntity.ok(res);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "20") int size
    ) {
        if (page < 0) page = 0;
        if (size <= 0) size = 20;
        Pageable pageable = PageRequest.of(page, size);
        var pageRes = medicamentService.list(q, pageable);
        Map<String, Object> body = Map.of(
                "content", pageRes.getContent(),
                "page", pageRes.getNumber(),
                "size", pageRes.getSize(),
                "totalElements", pageRes.getTotalElements(),
                "totalPages", pageRes.getTotalPages()
        );
        return ResponseEntity.ok(body);
    }

    @GetMapping("/{code}")
    public ResponseEntity<MedicamentResponse> get(@PathVariable Long code) {
        var res = medicamentService.get(code);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{code}")
    public ResponseEntity<MedicamentResponse> update(@PathVariable Long code, @RequestBody MedicamentRequest req) {
        var res = medicamentService.update(code, req);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable Long code) {
        boolean ok = medicamentService.delete(code);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
