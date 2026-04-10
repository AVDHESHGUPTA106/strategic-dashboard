package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.PerformanceSummary;
import com.dashboard.strategic.repository.PerformanceSummaryRepository;
import com.dashboard.strategic.service.DashboardAggregateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API for Business Performance Summary KPIs.
 * Base path: /api/v1/summary
 */
@RestController
@RequestMapping("/api/v1/summary")
@RequiredArgsConstructor
public class PerformanceSummaryController {

    private final PerformanceSummaryRepository repository;
    private final DashboardAggregateService aggregateService;

    /** GET /api/v1/summary — all summary records */
    @GetMapping
    public List<PerformanceSummary> getAll() {
        return repository.findAll();
    }

    /** GET /api/v1/summary/latest — most recent summary record */
    @GetMapping("/latest")
    public ResponseEntity<PerformanceSummary> getLatest() {
        return repository.findTopByOrderByIdDesc()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** GET /api/v1/summary/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<PerformanceSummary> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/v1/summary — create a new summary record */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PerformanceSummary create(@Valid @RequestBody PerformanceSummary summary) {
        return repository.save(summary);
    }

    /** PUT /api/v1/summary/{id} — update an existing record */
    @PutMapping("/{id}")
    public ResponseEntity<PerformanceSummary> update(
            @PathVariable Long id,
            @Valid @RequestBody PerformanceSummary incoming) {
        return repository.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(repository.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/summary/dashboard — complete dashboard snapshot aggregated
     * by the service layer.
     */
    @GetMapping("/dashboard")
    public Map<String, Object> fullDashboard() {
        return aggregateService.buildFullDashboardSnapshot();
    }
}
