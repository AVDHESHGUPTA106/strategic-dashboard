package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * AI-generated textual performance summary displayed in the dashboard's
 * "Performance Summary" panel.
 */
@Entity
@Table(name = "ai_summary")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** The full AI-generated narrative text. */
    @NotBlank
    @Column(name = "summary_text", nullable = false, columnDefinition = "TEXT")
    private String summaryText;

    /** When this summary was generated. */
    @Column(name = "generated_at")
    private LocalDateTime generatedAt;

    /** Model or source that produced the summary, e.g. "GPT-4o". */
    @Column(name = "model_source", length = 80)
    private String modelSource;

    /** Reporting period this summary covers, e.g. "Q3 2025". */
    @Column(name = "reporting_period", length = 20)
    private String reportingPeriod;
}
