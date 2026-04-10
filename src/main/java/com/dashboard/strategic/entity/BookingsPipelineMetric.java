package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Bookings &amp; Pipeline snapshot — top-level metrics showing volume and
 * value deltas vs. prior period (e.g. -48% volume).
 */
@Entity
@Table(name = "bookings_pipeline_metric")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingsPipelineMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Descriptive label, e.g. "Deal Volume", "Pipeline Value". */
    @NotBlank
    @Column(name = "metric_name", nullable = false, length = 100)
    private String metricName;

    /**
     * Percentage delta in volume vs. target or prior period.
     * Negative indicates decline.
     */
    @Column(name = "volume_delta_pct")
    private Double volumeDeltaPct;

    /**
     * Percentage delta in value vs. target or prior period.
     */
    @Column(name = "value_delta_pct")
    private Double valueDeltaPct;

    /** Absolute current value (in millions). */
    @Column(name = "current_value_m")
    private Double currentValueM;

    /** Reporting period, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
