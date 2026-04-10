package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A row in the "Risk Drivers (What's Driving This)" table.
 * Each row captures one identified risk with its severity and the latest
 * commentary from the risk owner.
 */
@Entity
@Table(name = "risk_driver")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiskDriver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Short description of the risk driver. */
    @NotBlank
    @Column(name = "description", nullable = false, length = 300)
    private String description;

    /**
     * Impact severity level shown as a badge on the dashboard.
     * CRITICAL maps to "Critical Delay"; OPERATIONAL to "Operational Risk".
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "impact_level", nullable = false, length = 30)
    private ImpactLevel impactLevel;

    /** Latest commentary or mitigation note from the risk owner. */
    @Column(name = "latest_commentary", columnDefinition = "TEXT")
    private String latestCommentary;

    /** Name of the risk owner or accountable team. */
    @Column(name = "owner", length = 120)
    private String owner;

    /** Reporting period this risk applies to. */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;

    public enum ImpactLevel {
        CRITICAL,       // e.g. "Critical Delay"
        OPERATIONAL,    // e.g. "Operational Risk"
        FINANCIAL,      // e.g. "Financial Exposure"
        REPUTATIONAL    // e.g. "Reputational Risk"
    }
}
