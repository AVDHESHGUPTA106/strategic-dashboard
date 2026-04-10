package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The "Bright Spot" highlight card — a single featured initiative that is
 * performing exceptionally well (e.g. DATA &amp; AI - PAIGO).
 */
@Entity
@Table(name = "bright_spot")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrightSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Initiative title, e.g. "DATA & AI - PAIGO". */
    @NotBlank
    @Column(name = "title", nullable = false, length = 120)
    private String title;

    /** Short sub-label, e.g. "Cloud & Data Platform". */
    @Column(name = "subtitle", length = 120)
    private String subtitle;

    /** Free-text description of revenue momentum. */
    @Column(name = "revenue_momentum_text", length = 500)
    private String revenueMomentumText;

    /** Free-text description of pipeline growth. */
    @Column(name = "pipeline_growth_text", length = 500)
    private String pipelineGrowthText;

    /** Numeric pipeline growth percentage (positive = growth). */
    @Column(name = "pipeline_growth_pct")
    private Double pipelineGrowthPct;

    /** Quarter the bright spot applies to, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
