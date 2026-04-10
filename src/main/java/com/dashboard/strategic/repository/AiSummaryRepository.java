package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.AiSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AiSummaryRepository extends JpaRepository<AiSummary, Long> {

    Optional<AiSummary> findTopByReportingPeriodOrderByGeneratedAtDesc(String reportingPeriod);

    Optional<AiSummary> findTopByOrderByGeneratedAtDesc();
}
