package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A single "Immediate Action" item displayed in the Leadership Focus section.
 */
@Entity
@Table(name = "leadership_action")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeadershipAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** The action text shown to leadership, e.g. "Fix conversion KPIs". */
    @NotBlank
    @Column(name = "action_text", nullable = false, length = 500)
    private String actionText;

    /**
     * Priority level: HIGH, MEDIUM, LOW.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 20)
    private Priority priority;

    /**
     * Category of the action.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", length = 30)
    private ActionType actionType;

    /** Owner or accountable leader. */
    @Column(name = "owner", length = 120)
    private String owner;

    /** Display order for sorting items on the dashboard. */
    @Column(name = "display_order")
    private Integer displayOrder;

    public enum Priority {
        HIGH, MEDIUM, LOW
    }

    public enum ActionType {
        REVENUE, PEOPLE, PROCESS, STRATEGY, TECHNOLOGY
    }
}
