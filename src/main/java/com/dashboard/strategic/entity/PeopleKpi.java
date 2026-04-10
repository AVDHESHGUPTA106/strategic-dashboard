package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * People KPI metrics — eNPS score deltas and related workforce indicators.
 */
@Entity
@Table(name = "people_kpi")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeopleKpi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** KPI name, e.g. "eNPS Score", "Attrition Rate". */
    @NotBlank
    @Column(name = "metric_name", nullable = false, length = 100)
    private String metricName;

    /**
     * Point-change vs. prior period.
     * Negative value means score dropped (e.g. -23 eNPS points).
     */
    @Column(name = "score_delta")
    private Integer scoreDelta;

    /** Current score value. */
    @Column(name = "current_score")
    private Integer currentScore;

    /** Benchmark or target score. */
    @Column(name = "target_score")
    private Integer targetScore;

    /** Short description or context note. */
    @Column(name = "description", length = 500)
    private String description;

    /** Reporting period, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
