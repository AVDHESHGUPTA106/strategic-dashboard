package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.StrategicInitiative;
import com.dashboard.strategic.repository.StrategicInitiativeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for Strategic Initiative cards.
 * Base path: /api/v1/initiatives
 */
@RestController
@RequestMapping("/api/v1/initiatives")
@RequiredArgsConstructor
public class StrategicInitiativeController {

    private final StrategicInitiativeRepository repository;

    /** GET /api/v1/initiatives — all initiatives */
    @GetMapping
    public List<StrategicInitiative> getAll() {
        return repository.findAll();
    }

    /** GET /api/v1/initiatives/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<StrategicInitiative> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/initiatives?status=ON_TRACK — filter by current status.
     * Accepted values: ON_TRACK, AT_RISK, OFF_TRACK, COMPLETED, NOT_STARTED
     */
    @GetMapping(params = "status")
    public List<StrategicInitiative> getByStatus(
            @RequestParam StrategicInitiative.InitiativeStatus status) {
        return repository.findByOverallStatus(status);
    }

    /** GET /api/v1/initiatives/esg — only ESG-tagged initiatives */
    @GetMapping("/esg")
    public List<StrategicInitiative> getEsg() {
        return repository.findByIsEsgCompliantTrue();
    }

    /** GET /api/v1/initiatives/technology — only Technology-tagged initiatives */
    @GetMapping("/technology")
    public List<StrategicInitiative> getTechnology() {
        return repository.findByIsTechnologyTrue();
    }

    /** GET /api/v1/initiatives/innovation — only Innovation-tagged initiatives */
    @GetMapping("/innovation")
    public List<StrategicInitiative> getInnovation() {
        return repository.findByIsInnovationTrue();
    }

    /** POST /api/v1/initiatives */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StrategicInitiative create(@Valid @RequestBody StrategicInitiative initiative) {
        return repository.save(initiative);
    }

    /** PUT /api/v1/initiatives/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<StrategicInitiative> update(
            @PathVariable Long id,
            @Valid @RequestBody StrategicInitiative incoming) {
        return repository.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(repository.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** PATCH /api/v1/initiatives/{id}/status — update just the status field */
    @PatchMapping("/{id}/status")
    public ResponseEntity<StrategicInitiative> updateStatus(
            @PathVariable Long id,
            @RequestParam StrategicInitiative.InitiativeStatus status) {
        return repository.findById(id).map(existing -> {
            existing.setOverallStatus(status);
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** DELETE /api/v1/initiatives/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
