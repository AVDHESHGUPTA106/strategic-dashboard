package com.dashboard.strategic.controller;

import com.dashboard.strategic.entity.RegionalMetric;
import com.dashboard.strategic.entity.BookingsPipelineMetric;
import com.dashboard.strategic.entity.PeopleKpi;
import com.dashboard.strategic.repository.RegionalMetricRepository;
import com.dashboard.strategic.repository.BookingsPipelineMetricRepository;
import com.dashboard.strategic.repository.PeopleKpiRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API for Top Risks &amp; Blockers metrics:
 *   - Revenue KPIs by region (AT, DE, GC)
 *   - Bookings &amp; Pipeline metrics
 *   - People KPIs (eNPS)
 *
 * Base path: /api/v1/risks
 */
@RestController
@RequestMapping("/api/v1/risks")
@RequiredArgsConstructor
public class RiskController {

    private final RegionalMetricRepository regionalRepo;
    private final BookingsPipelineMetricRepository bookingsRepo;
    private final PeopleKpiRepository peopleRepo;

    // ── Regional Revenue KPIs ─────────────────────────────────────────────────

    /** GET /api/v1/risks/regional — all regional metrics */
    @GetMapping("/regional")
    public List<RegionalMetric> getAllRegional() {
        return regionalRepo.findAll();
    }

    /** GET /api/v1/risks/regional/{regionCode} — e.g. AT, DE, GC */
    @GetMapping("/regional/{regionCode}")
    public List<RegionalMetric> getByRegion(@PathVariable String regionCode) {
        return regionalRepo.findByRegionCodeIgnoreCase(regionCode);
    }

    /** POST /api/v1/risks/regional */
    @PostMapping("/regional")
    @ResponseStatus(HttpStatus.CREATED)
    public RegionalMetric createRegional(@Valid @RequestBody RegionalMetric metric) {
        return regionalRepo.save(metric);
    }

    /** PUT /api/v1/risks/regional/{id} */
    @PutMapping("/regional/{id}")
    public ResponseEntity<RegionalMetric> updateRegional(
            @PathVariable Long id,
            @Valid @RequestBody RegionalMetric incoming) {
        return regionalRepo.findById(id).map(existing -> {
            incoming.setId(existing.getId());
            return ResponseEntity.ok(regionalRepo.save(incoming));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ── Bookings & Pipeline ───────────────────────────────────────────────────

    /** GET /api/v1/risks/bookings — all bookings/pipeline metrics */
    @GetMapping("/bookings")
    public List<BookingsPipelineMetric> getAllBookings() {
        return bookingsRepo.findAll();
    }

    /** GET /api/v1/risks/bookings/{id} */
    @GetMapping("/bookings/{id}")
    public ResponseEntity<BookingsPipelineMetric> getBookingById(@PathVariable Long id) {
        return bookingsRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/v1/risks/bookings */
    @PostMapping("/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingsPipelineMetric createBooking(@Valid @RequestBody BookingsPipelineMetric metric) {
        return bookingsRepo.save(metric);
    }

    // ── People KPIs ───────────────────────────────────────────────────────────

    /** GET /api/v1/risks/people — all People KPI metrics */
    @GetMapping("/people")
    public List<PeopleKpi> getAllPeople() {
        return peopleRepo.findAll();
    }

    /** GET /api/v1/risks/people/{id} */
    @GetMapping("/people/{id}")
    public ResponseEntity<PeopleKpi> getPeopleById(@PathVariable Long id) {
        return peopleRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/v1/risks/people */
    @PostMapping("/people")
    @ResponseStatus(HttpStatus.CREATED)
    public PeopleKpi createPeople(@Valid @RequestBody PeopleKpi kpi) {
        return peopleRepo.save(kpi);
    }

    // ── Aggregate risk snapshot ───────────────────────────────────────────────

    /**
     * GET /api/v1/risks/snapshot — single response with all risk categories
     * combined for dashboard consumption.
     */
    @GetMapping("/snapshot")
    public Map<String, Object> snapshot() {
        return Map.of(
            "regionalKpis",   regionalRepo.findAll(),
            "bookings",       bookingsRepo.findAll(),
            "peopleKpis",     peopleRepo.findAll()
        );
    }
}
