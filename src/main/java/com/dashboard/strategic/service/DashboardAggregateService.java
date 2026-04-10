package com.dashboard.strategic.service;

import com.dashboard.strategic.entity.*;
import com.dashboard.strategic.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Aggregation service that assembles the complete dashboard payload by
 * calling individual endpoints via the injected Spring RestClient.
 *
 * <p>Using RestClient (Spring 6 / Boot 3) instead of the deprecated
 * RestTemplate to demonstrate the new synchronous fluent API.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardAggregateService {

    // Repositories — used for direct data access when building sub-payloads
    private final PerformanceSummaryRepository summaryRepo;
    private final BrightSpotRepository brightSpotRepo;
    private final RegionalMetricRepository regionalRepo;
    private final BookingsPipelineMetricRepository bookingsRepo;
    private final PeopleKpiRepository peopleRepo;
    private final AiSummaryRepository aiRepo;
    private final LeadershipActionRepository leadershipRepo;
    private final RiskDriverRepository riskRepo;
    private final StrategicInitiativeRepository initiativeRepo;

    /**
     * Spring 6 RestClient — injected via {@link com.dashboard.strategic.config.RestClientConfig}.
     * Demonstrates consuming internal REST APIs instead of going direct to the DB.
     */
    private final RestClient internalRestClient;

    /**
     * Fetches the latest performance summary via the REST API — demonstrates
     * the new Spring RestClient fluent API.
     */
    public PerformanceSummary fetchSummaryViaRestClient() {
        log.info("Fetching performance summary via RestClient ...");
        return internalRestClient
                .get()
                .uri("/api/v1/summary/latest")
                .retrieve()
                .body(PerformanceSummary.class);
    }

    /**
     * Fetches all risk drivers via the REST API.
     */
    public List<RiskDriver> fetchRiskDriversViaRestClient() {
        log.info("Fetching risk drivers via RestClient ...");
        // RestClient can deserialise to a generic List using ParameterizedTypeReference
        return internalRestClient
                .get()
                .uri("/api/v1/risks/drivers")
                .retrieve()
                .body(new org.springframework.core.ParameterizedTypeReference<List<RiskDriver>>() {});
    }

    /**
     * Assembles a full dashboard snapshot directly from repositories.
     * Suitable for use as an aggregate response payload.
     */
    public Map<String, Object> buildFullDashboardSnapshot() {
        return Map.of(
            "summary",       summaryRepo.findTopByOrderByIdDesc().orElse(null),
            "brightSpot",    brightSpotRepo.findTopByOrderByIdDesc().orElse(null),
            "regionalKpis",  regionalRepo.findAll(),
            "bookings",      bookingsRepo.findAll(),
            "peopleKpis",    peopleRepo.findAll(),
            "aiSummary",     aiRepo.findTopByOrderByGeneratedAtDesc().orElse(null),
            "leadership",    leadershipRepo.findAllByOrderByDisplayOrderAsc(),
            "riskDrivers",   riskRepo.findAll(),
            "initiatives",   initiativeRepo.findAll()
        );
    }
}
