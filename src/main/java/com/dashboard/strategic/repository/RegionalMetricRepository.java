package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.RegionalMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegionalMetricRepository extends JpaRepository<RegionalMetric, Long> {

    List<RegionalMetric> findByReportingPeriod(String reportingPeriod);

    List<RegionalMetric> findByRegionCodeIgnoreCase(String regionCode);
}
