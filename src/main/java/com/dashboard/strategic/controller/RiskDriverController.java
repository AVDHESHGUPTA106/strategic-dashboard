package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.RiskDriver;
import com.dashboard.strategic.repository.RiskDriverRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for Risk Drivers (What's Driving This table).
 * Base path: /api/v1/risks/drivers
 */
@RestController
@RequestMapping("/api/v1/risks/drivers")
@RequiredArgsConstructor
public class RiskDriverController {

    private final RiskDriverRepository repository;

    /** GET /api/v1/risks/drivers — all risk driver rows */
    @GetMapping
    public List<RiskDriver> getAll() {
        return repository.findAll();
    }

    /** GET /api/v1/risks/drivers/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<RiskDriver> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/risks/drivers?impact=CRITICAL — filter by impact level.
     * Accepted values: CRITICAL, OPERATIONAL, FINANCIAL, REPUTATIONAL
     */
    @GetMapping(params = "impact")
    public List<RiskDriver> getByImpact(@RequestParam RiskDriver.ImpactLevel impact) {
        return repository.findByImpactLevel(impact);
    }

    /**
     * GET /api/v1/risks/drivers?period=Q3+2025 — filter by reporting period.
     */
    @GetMapping(params = "period")
    public List<RiskDriver> getByPeriod(@RequestParam String period) {
        return repository.findByReportingPeriod(period);
    }

    /** POST /api/v1/risks/drivers */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RiskDriver create(@Valid @RequestBody RiskDriver driver) {
        return repository.save(driver);
    }

    /** PUT /api/v1/risks/drivers/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<RiskDriver> update(
            @PathVariable Long id,
            @Valid @RequestBody RiskDriver incoming) {
        return repository.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(repository.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** DELETE /api/v1/risks/drivers/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
