package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Revenue KPI metric broken down by geographic region
 * (e.g. AT = Austria, DE = Germany, GC = Global/Consolidated).
 */
@Entity
@Table(name = "regional_metric")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegionalMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * ISO-style region code: AT (Austria), DE (Germany), GC (Global/Consolidated).
     */
    @NotBlank
    @Column(name = "region_code", nullable = false, length = 10)
    private String regionCode;

    /** Full region name for display. */
    @Column(name = "region_name", length = 80)
    private String regionName;

    /**
     * Revenue delta vs. target, expressed as a percentage.
     * Negative values indicate under-performance.
     */
    @Column(name = "revenue_delta_pct")
    private Double revenueDeltaPct;

    /** Actual revenue figure (in millions). */
    @Column(name = "actual_revenue_m")
    private Double actualRevenueM;

    /** Target revenue figure (in millions). */
    @Column(name = "target_revenue_m")
    private Double targetRevenueM;

    /** Reporting period, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
