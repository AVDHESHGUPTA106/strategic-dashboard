package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * A detailed initiative card shown in the Strategic Initiatives List section.
 * Each card can carry technology, innovation, and ESG tags.
 */
@Entity
@Table(name = "strategic_initiative")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StrategicInitiative {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Full initiative title. */
    @NotBlank
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    /** Short description or abstract. */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /** Target completion date. */
    @Column(name = "target_date")
    private LocalDate targetDate;

    /** Current execution status. */
    @Enumerated(EnumType.STRING)
    @Column(name = "overall_status", nullable = false, length = 20)
    private InitiativeStatus overallStatus;

    /** True when this initiative carries an ESG tag/flag. */
    @Column(name = "is_esg_compliant", nullable = false)
    private Boolean isEsgCompliant;

    /** True when tagged as a Technology initiative. */
    @Column(name = "is_technology", nullable = false)
    private Boolean isTechnology;

    /** True when tagged as an Innovation initiative. */
    @Column(name = "is_innovation", nullable = false)
    private Boolean isInnovation;

    /** Business domain or division, e.g. "Cloud & Data", "Finance". */
    @Column(name = "domain", length = 100)
    private String domain;

    /** Initiative owner or accountable executive. */
    @Column(name = "owner", length = 120)
    private String owner;

    /** Percentage of initiative milestones completed (0-100). */
    @Column(name = "completion_pct")
    private Integer completionPct;

    public enum InitiativeStatus {
        ON_TRACK,
        AT_RISK,
        OFF_TRACK,
        COMPLETED,
        NOT_STARTED
    }
}
