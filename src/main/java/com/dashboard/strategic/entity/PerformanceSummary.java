package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Captures the top-level Business Performance Summary KPI card:
 * total initiatives, status breakdown, and the executive KPI percentage.
 */
@Entity
@Table(name = "performance_summary")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(0)
    @Column(name = "total_initiatives", nullable = false)
    private Integer totalInitiatives;

    @NotNull
    @Min(0)
    @Column(name = "on_track_count", nullable = false)
    private Integer onTrackCount;

    @NotNull
    @Min(0)
    @Column(name = "at_risk_count", nullable = false)
    private Integer atRiskCount;

    @NotNull
    @Min(0)
    @Column(name = "off_track_count", nullable = false)
    private Integer offTrackCount;

    /** Executive Status KPI — percentage (0-100). */
    @NotNull
    @Min(0)
    @Max(100)
    @Column(name = "kpi_percentage", nullable = false)
    private Integer kpiPercentage;

    /** Reporting period label, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
