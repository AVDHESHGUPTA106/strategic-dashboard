package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.PerformanceSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerformanceSummaryRepository extends JpaRepository<PerformanceSummary, Long> {

    Optional<PerformanceSummary> findTopByReportingPeriodOrderByIdDesc(String reportingPeriod);

    Optional<PerformanceSummary> findTopByOrderByIdDesc();
}
