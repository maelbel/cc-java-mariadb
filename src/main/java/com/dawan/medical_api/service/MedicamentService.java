package com.dawan.medical_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dawan.medical_api.dto.MedicamentRequest;
import com.dawan.medical_api.dto.MedicamentResponse;
import com.dawan.medical_api.entity.Medicament;
import com.dawan.medical_api.repository.MedicamentRepository;

@Service
public class MedicamentService {

    private final MedicamentRepository medicamentRepository;

    public MedicamentService(MedicamentRepository medicamentRepository) {
        this.medicamentRepository = medicamentRepository;
    }

    public MedicamentResponse create(MedicamentRequest req) {
        Medicament m = new Medicament();
        m.setLibelle(req.getLibelle());
        Medicament saved = medicamentRepository.save(m);
        return toResponse(saved);
    }

    public MedicamentResponse update(Long code, MedicamentRequest req) {
        var opt = medicamentRepository.findById(code);
        if (opt.isEmpty()) return null;
        Medicament m = opt.get();
        m.setLibelle(req.getLibelle());
        Medicament saved = medicamentRepository.save(m);
        return toResponse(saved);
    }

    public boolean delete(Long code) {
        if (!medicamentRepository.existsById(code)) return false;
        medicamentRepository.deleteById(code);
        return true;
    }

    public MedicamentResponse get(Long code) {
        return medicamentRepository.findById(code).map(this::toResponse).orElse(null);
    }

    public Page<MedicamentResponse> list(String q, Pageable pageable) {
        Page<Medicament> page = medicamentRepository.findByLibelleContaining(q == null ? "" : q, pageable)
                .stream() // findByLibelleContaining returns List per repo; adapt
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    int start = (int) pageable.getOffset();
                    int end = Math.min((start + pageable.getPageSize()), list.size());
                    List<Medicament> content = list.subList(start, Math.max(start, end));
                    return new org.springframework.data.domain.PageImpl<>(content, pageable, list.size());
                }));
        return page.map(this::toResponse);
    }

    private MedicamentResponse toResponse(Medicament m) {
        return new MedicamentResponse(m.getCode(), m.getLibelle());
    }
}
