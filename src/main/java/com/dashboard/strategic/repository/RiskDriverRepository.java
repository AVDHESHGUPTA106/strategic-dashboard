package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.RiskDriver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RiskDriverRepository extends JpaRepository<RiskDriver, Long> {

    List<RiskDriver> findByImpactLevel(RiskDriver.ImpactLevel impactLevel);

    List<RiskDriver> findByReportingPeriod(String reportingPeriod);
}
