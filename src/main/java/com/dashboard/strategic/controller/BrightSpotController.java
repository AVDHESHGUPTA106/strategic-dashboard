package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.BrightSpot;
import com.dashboard.strategic.repository.BrightSpotRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for the Bright Spot highlight card.
 * Base path: /api/v1/bright-spot
 */
@RestController
@RequestMapping("/api/v1/bright-spot")
@RequiredArgsConstructor
public class BrightSpotController {

    private final BrightSpotRepository repository;

    /** GET /api/v1/bright-spot — all bright-spot records */
    @GetMapping
    public List<BrightSpot> getAll() {
        return repository.findAll();
    }

    /** GET /api/v1/bright-spot/latest — most recent record */
    @GetMapping("/latest")
    public ResponseEntity<BrightSpot> getLatest() {
        return repository.findTopByOrderByIdDesc()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** GET /api/v1/bright-spot/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<BrightSpot> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/bright-spot?period=Q3+2025 — filter by reporting period.
     * When period is absent returns all records.
     */
    @GetMapping(params = "period")
    public List<BrightSpot> getByPeriod(@RequestParam String period) {
        return repository.findByReportingPeriod(period);
    }

    /** POST /api/v1/bright-spot */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BrightSpot create(@Valid @RequestBody BrightSpot brightSpot) {
        return repository.save(brightSpot);
    }

    /** PUT /api/v1/bright-spot/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<BrightSpot> update(
            @PathVariable Long id,
            @Valid @RequestBody BrightSpot incoming) {
        return repository.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(repository.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** DELETE /api/v1/bright-spot/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
