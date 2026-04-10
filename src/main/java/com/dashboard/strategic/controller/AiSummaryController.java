package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.AiSummary;
import com.dashboard.strategic.repository.AiSummaryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for the AI-generated Performance Summary narrative.
 * Base path: /api/v1/ai-summary
 */
@RestController
@RequestMapping("/api/v1/ai-summary")
@RequiredArgsConstructor
public class AiSummaryController {

    private final AiSummaryRepository repository;

    /** GET /api/v1/ai-summary — all summaries */
    @GetMapping
    public List<AiSummary> getAll() {
        return repository.findAll();
    }

    /** GET /api/v1/ai-summary/latest — most recently generated summary */
    @GetMapping("/latest")
    public ResponseEntity<AiSummary> getLatest() {
        return repository.findTopByOrderByGeneratedAtDesc()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** GET /api/v1/ai-summary/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<AiSummary> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/ai-summary?period=Q3+2025 — latest summary for a period.
     */
    @GetMapping(params = "period")
    public ResponseEntity<AiSummary> getByPeriod(@RequestParam String period) {
        return repository.findTopByReportingPeriodOrderByGeneratedAtDesc(period)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/v1/ai-summary — store a new generated summary */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AiSummary create(@Valid @RequestBody AiSummary summary) {
        return repository.save(summary);
    }

    /** DELETE /api/v1/ai-summary/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
