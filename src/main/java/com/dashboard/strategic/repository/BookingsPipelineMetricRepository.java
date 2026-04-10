package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.BookingsPipelineMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingsPipelineMetricRepository extends JpaRepository<BookingsPipelineMetric, Long> {

    List<BookingsPipelineMetric> findByReportingPeriod(String reportingPeriod);
}
