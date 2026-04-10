package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.LeadershipAction;
import com.dashboard.strategic.repository.LeadershipActionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for Leadership Focus — Immediate Action items.
 * Base path: /api/v1/leadership
 */
@RestController
@RequestMapping("/api/v1/leadership")
@RequiredArgsConstructor
public class LeadershipActionController {

    private final LeadershipActionRepository repository;

    /** GET /api/v1/leadership — all actions, ordered by display position */
    @GetMapping
    public List<LeadershipAction> getAll() {
        return repository.findAllByOrderByDisplayOrderAsc();
    }

    /** GET /api/v1/leadership/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<LeadershipAction> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/v1/leadership?priority=HIGH — filter by priority level.
     */
    @GetMapping(params = "priority")
    public List<LeadershipAction> getByPriority(
            @RequestParam LeadershipAction.Priority priority) {
        return repository.findByPriorityOrderByDisplayOrderAsc(priority);
    }

    /** POST /api/v1/leadership */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeadershipAction create(@Valid @RequestBody LeadershipAction action) {
        return repository.save(action);
    }

    /** PUT /api/v1/leadership/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<LeadershipAction> update(
            @PathVariable Long id,
            @Valid @RequestBody LeadershipAction incoming) {
        return repository.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(repository.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** DELETE /api/v1/leadership/{id} */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
